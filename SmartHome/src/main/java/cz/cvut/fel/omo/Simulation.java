package cz.cvut.fel.omo;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.DeviceAPI;
import cz.cvut.fel.omo.entity.house.House;
import cz.cvut.fel.omo.entity.people.HouseholdMember;
import cz.cvut.fel.omo.entity.sport.SportsEquipment;
import cz.cvut.fel.omo.event.EventHandler;
import cz.cvut.fel.omo.event.EventManager;
import cz.cvut.fel.omo.event.EventType;

import java.util.*;

public class Simulation {
    private final House house;
    private final List<HouseholdMember> people;
    private final List<SportsEquipment> sports;
    private final EventManager eventManager;
    private final Random random = new Random();
    private final DeviceAPI deviceAPI;
    private final List<Device> divices;
    private final List<EventHandler> handlers = new ArrayList<>();

    public Simulation(House house, List<HouseholdMember> people, DeviceAPI deviceAPI) {
        this.house = house;
        this.people = people;
        this.eventManager = EventManager.getInstance();
        this.deviceAPI = deviceAPI;
        this.sports = house.getFloors().stream()
                .flatMap(f -> f.getRooms().stream())
                .flatMap(r -> r.getSportsEquipments().stream())
                .toList();


        this.divices = deviceAPI.getDevices();

        this.handlers.addAll(people);
        this.handlers.addAll(divices);
    }

    public void run(int steps) {
        for (int i = 0; i < steps; i++) {
            simulationStep();
        }
    }

    private void simulationStep() {
        eventManager.getHappenedEvents().stream()
                .filter(e -> !e.isHandled())
                .forEach(e -> eventManager.dispatchEvent(e, handlers));

        for (HouseholdMember person : people) {
            if (!person.isAvailable()) continue;

            if (Math.random() < 0.5) {
                tryUseDevice(person);
            } else {
                tryDoSport(person);
            }
        }

        deviceAPI.updateConsumptionForAllDevices();
        divices.forEach(Device::eventOccuired);
        people.forEach(HouseholdMember::eventOccuired);
        people.forEach(HouseholdMember::finishActivityIfNeeded);
        deviceAPI.finishAllRepairs();
        deviceAPI.turnOffAllButSensors();

    }

    private void tryUseDevice(HouseholdMember person) {
        List<Device> devicesToUse = deviceAPI.getUsableDevices();
        if (devicesToUse.isEmpty()) {
            wander(person);
            return;
        }

        Collections.shuffle(devicesToUse, random);

        for (Device device : devicesToUse) {
            person.turnOnDevice(device);
            if (person.useDevice(device)) {
                return;

            }
            person.turnOffDevice(device);
        }

        wander(person);
    }

    private void tryDoSport(HouseholdMember person) {
        List<SportsEquipment> available = sports.stream()
                .filter(eq -> eq.getAmountAvailable() > 0)
                .toList();

        if (available.isEmpty()) {
            wander(person);
            return;
        }

        List<SportsEquipment> shuffled = new ArrayList<>(available);
        Collections.shuffle(shuffled, random);

        for (SportsEquipment eq : shuffled) {
            person.moveTo(eq.getLocation());
            if (person.useSportsEquipment(eq)) {
                return;
            }
        }

        wander(person);
    }
    public void wander(HouseholdMember person) {
        person.moveTo(house.getRandomRoom());
    }

    public House getHouse() {
        return house;
    }
    public List<HouseholdMember> getPeople() {
        return people;
    }
    public DeviceAPI getDeviceAPI() {
        return deviceAPI;
    }

}