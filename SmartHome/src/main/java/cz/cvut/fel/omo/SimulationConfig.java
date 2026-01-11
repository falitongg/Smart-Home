package cz.cvut.fel.omo;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.DeviceAPI;
import cz.cvut.fel.omo.entity.devices.factory.DeviceFactory;
import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Floor;
import cz.cvut.fel.omo.entity.house.House;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.house.util.RoomType;
import cz.cvut.fel.omo.entity.people.HouseholdMember;
import cz.cvut.fel.omo.entity.people.Role;
import cz.cvut.fel.omo.entity.people.util.RoleFactory;
import cz.cvut.fel.omo.entity.people.util.RoleName;
import cz.cvut.fel.omo.entity.sport.SportsEquipment;
import cz.cvut.fel.omo.entity.sport.SportsEquipmentType;

import java.util.List;

import static cz.cvut.fel.omo.entity.people.util.RoleName.*;

public class SimulationConfig {

    private final DeviceAPI deviceAPI;

    public SimulationConfig() {
        this.deviceAPI = new DeviceAPI();
    }

    public Simulation createSimulation() {
        House house = createHouse();
        List<HouseholdMember> people = createPeople(house);
        return new Simulation(house, people, deviceAPI);
    }

    public House createHouse() {
        House house = new House();

        // --- Floors ---
        Floor ground = new Floor(0, "Ground Floor", house);
        Floor first = new Floor(1, "First Floor", house);
        house.addFloor(ground);
        house.addFloor(first);

        // --- Rooms ---
        Room kitchen = new Room(RoomType.KITCHEN, ground);
        Room livingRoom = new Room(RoomType.LIVINGROOM, ground);
        Room bathroom = new Room(RoomType.BATHROOM, ground);
        Room garden = new Room(RoomType.GARDEN, ground);

        Room bedroomParents = new Room(RoomType.BEDROOM, first);
        Room bedroomKids = new Room(RoomType.BEDROOM, first);

        ground.addRoom(kitchen);
        ground.addRoom(livingRoom);
        ground.addRoom(bathroom);
        ground.addRoom(garden);
        first.addRoom(bedroomParents);
        first.addRoom(bedroomKids);

        // --- Devices (20 kusů, 8 typů) ---
        Device fridge = DeviceFactory.createDevice(DeviceType.FRIDGE, kitchen, "Fridge", deviceAPI);
        kitchen.addDevice(fridge);
        deviceAPI.registerDevice(fridge);
        Device stove = DeviceFactory.createDevice(DeviceType.STOVE, kitchen, "Stove", deviceAPI);
        deviceAPI.registerDevice(stove);
        kitchen.addDevice(stove);
        Device washingMachine = DeviceFactory.createDevice(DeviceType.WASHING_MACHINE, bathroom, "Washer", deviceAPI);
        deviceAPI.registerDevice(washingMachine);
        bathroom.addDevice(washingMachine);

        Device cd = DeviceFactory.createDevice(DeviceType.CD_PLAYER, livingRoom, "CD", deviceAPI);
        deviceAPI.registerDevice(cd);
        livingRoom.addDevice(cd);
        Device blinds = DeviceFactory.createDevice(DeviceType.BLINDS, livingRoom, "Blinds", deviceAPI);
        deviceAPI.registerDevice(blinds);
        livingRoom.addDevice(blinds);
        Device window = DeviceFactory.createDevice(DeviceType.SMART_WINDOW, livingRoom, "Window", deviceAPI);
        deviceAPI.registerDevice(window);
        livingRoom.addDevice(window);

        Device AC = DeviceFactory.createDevice(DeviceType.AIR_CONDITIONER, bathroom, "AC", deviceAPI);
        bathroom.addDevice(AC);
        deviceAPI.registerDevice(AC);

        Device breaker = DeviceFactory.createDevice(DeviceType.CIRCUIT_BREAKER, garden, "Breaker", deviceAPI);
        garden.addDevice(breaker);
        deviceAPI.registerDevice(breaker);



        // + senzory
        Device windSensor = DeviceFactory.createSensor(SensorType.WIND, garden, "Wind sensor");
        garden.addDevice(windSensor);
        deviceAPI.registerDevice(windSensor);

        Device humiditySensor = DeviceFactory.createSensor(SensorType.HUMIDITY, bathroom, "Humidity sensor");
        deviceAPI.registerDevice(humiditySensor);
        bathroom.addDevice(humiditySensor);

        Device noiseSensor = DeviceFactory.createSensor(SensorType.NOISE, livingRoom, "Noise sensor");
        deviceAPI.registerDevice(noiseSensor);
        livingRoom.addDevice(noiseSensor);

        Device tempSensor = DeviceFactory.createSensor(SensorType.TEMPERATURE, bedroomParents, "Temperature sensor");
        deviceAPI.registerDevice(tempSensor);
        bedroomParents.addDevice(tempSensor);

        // --- Sports equipment (5 kusů) ---
        garden.addSportsEquipment(new SportsEquipment(garden, SportsEquipmentType.BICYCLE, 3));
        garden.addSportsEquipment(new SportsEquipment(garden, SportsEquipmentType.SKI, 2));

        return house;
    }

    public List<HouseholdMember> createPeople(House house) {
        Room startRoom = house.getFloors().get(1).getRooms().get(0);

        return List.of(
                new HouseholdMember("Mom", RoleFactory.mom(), startRoom, deviceAPI),
                new HouseholdMember("Dad", RoleFactory.dad(), startRoom, deviceAPI),
                new HouseholdMember("Daughter", RoleFactory.daughter(), startRoom, deviceAPI),
                new HouseholdMember("Son", RoleFactory.son(), startRoom, deviceAPI),
                new HouseholdMember("Baby", RoleFactory.baby(), startRoom, deviceAPI),
                new HouseholdMember("Dog", RoleFactory.pet(), startRoom, deviceAPI)
        );
    }
}
