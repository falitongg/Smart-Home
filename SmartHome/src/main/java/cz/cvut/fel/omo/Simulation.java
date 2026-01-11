package cz.cvut.fel.omo;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.DeviceAPI;
import cz.cvut.fel.omo.entity.house.House;
import cz.cvut.fel.omo.entity.people.HouseholdMember;
import cz.cvut.fel.omo.entity.sport.SportsEquipment;
import cz.cvut.fel.omo.event.EventManager;
import cz.cvut.fel.omo.event.EventSource;
import cz.cvut.fel.omo.event.EventType;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Simulation {
    private final House house;
    private final List<HouseholdMember> people;
    private final List<SportsEquipment> sports;
    private final EventManager eventManager;
    private final Random random = new Random();
    private final DeviceAPI deviceAPI;

    public Simulation(House house, List<HouseholdMember> people, DeviceAPI deviceAPI) {
        this.house = house;
        this.people = people;
        this.eventManager = EventManager.getInstance();
        this.deviceAPI = deviceAPI;
        this.sports = house.getFloors().stream()
                .flatMap(f -> f.getRooms().stream())
                .flatMap(r -> r.getSportsEquipments().stream())
                .toList();

        // registrace handlerů
        people.forEach(p ->
                Arrays.stream(EventType.values())
                        .forEach(t -> eventManager.registerHandler(t, p))
        );
    }

    public void run(int steps) {
        for (int i = 0; i < steps; i++) {
            simulationStep();
        }
    }

    private void simulationStep() {
        // 1️⃣ Náhodné generování eventů osobami
        people.forEach(HouseholdMember::eventOccuired);

        // 2️⃣ Náhodná aktivita osob
        for (HouseholdMember person : people) {
            if (!person.isAvailable()) continue;

            if (random.nextBoolean()) {
                tryUseDevice(person);
            } else {
                tryDoSport(person);
            }
        }

        // 3️⃣ Odbavení eventů
        eventManager.getHappenedEvents()
                .stream()
                .filter(e -> !e.isHandled())
                .forEach(eventManager::dispatchEvent);
        deviceAPI.updateConsumptionForAllDevices();

    }

    private void tryUseDevice(HouseholdMember person) {
        List<Device> devices = person.getCurrentRoom().getDevices();
        if (devices.isEmpty()) return;

        Device device = devices.get(random.nextInt(devices.size()));
        person.turnOnDevice(device);
        person.useDevice(device);
    }

    private void tryDoSport(HouseholdMember person) {
        if (sports.isEmpty()) return;

        SportsEquipment eq = sports.get(random.nextInt(sports.size()));
        person.moveTo(eq.getLocation());
        person.useSportsEquipment(eq);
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