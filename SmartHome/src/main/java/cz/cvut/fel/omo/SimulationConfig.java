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
import cz.cvut.fel.omo.entity.people.util.RoleFactory;
import cz.cvut.fel.omo.entity.sport.SportsEquipment;
import cz.cvut.fel.omo.entity.sport.SportsEquipmentType;

import java.util.List;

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
        Device fridge1 = DeviceFactory.createDevice(DeviceType.FRIDGE, kitchen, "Fridge1", deviceAPI);
        kitchen.addDevice(fridge1);
        deviceAPI.registerDevice(fridge1);
        Device stove = DeviceFactory.createDevice(DeviceType.STOVE, kitchen, "Stove", deviceAPI);
        deviceAPI.registerDevice(stove);
        kitchen.addDevice(stove);
        Device stove1 = DeviceFactory.createDevice(DeviceType.STOVE, kitchen, "Stove1", deviceAPI);
        deviceAPI.registerDevice(stove1);
        kitchen.addDevice(stove1);
        Device washingMachine = DeviceFactory.createDevice(DeviceType.WASHING_MACHINE, bathroom, "Washer", deviceAPI);
        deviceAPI.registerDevice(washingMachine);
        bathroom.addDevice(washingMachine);
        Device washingMachine1 = DeviceFactory.createDevice(DeviceType.WASHING_MACHINE, bathroom, "Washer1", deviceAPI);
        deviceAPI.registerDevice(washingMachine1);
        bathroom.addDevice(washingMachine1);

        Device cd = DeviceFactory.createDevice(DeviceType.CD_PLAYER, livingRoom, "CD", deviceAPI);
        deviceAPI.registerDevice(cd);
        livingRoom.addDevice(cd);
        Device cd1 = DeviceFactory.createDevice(DeviceType.CD_PLAYER, livingRoom, "CD1", deviceAPI);
        deviceAPI.registerDevice(cd1);
        livingRoom.addDevice(cd1);
        Device cd2 = DeviceFactory.createDevice(DeviceType.CD_PLAYER, livingRoom, "CD2", deviceAPI);
        deviceAPI.registerDevice(cd2);
        livingRoom.addDevice(cd2);
        Device blinds = DeviceFactory.createDevice(DeviceType.BLINDS, livingRoom, "Blinds", deviceAPI);
        deviceAPI.registerDevice(blinds);
        livingRoom.addDevice(blinds);
        Device blinds1 = DeviceFactory.createDevice(DeviceType.BLINDS, livingRoom, "Blinds1", deviceAPI);
        deviceAPI.registerDevice(blinds1);
        livingRoom.addDevice(blinds1);
        Device window = DeviceFactory.createDevice(DeviceType.SMART_WINDOW, livingRoom, "Window", deviceAPI);
        deviceAPI.registerDevice(window);
        livingRoom.addDevice(window);
        Device window1 = DeviceFactory.createDevice(DeviceType.SMART_WINDOW, livingRoom, "Window1", deviceAPI);
        deviceAPI.registerDevice(window1);
        livingRoom.addDevice(window1);

        Device AC = DeviceFactory.createDevice(DeviceType.AIR_CONDITIONER, bathroom, "AC", deviceAPI);
        bathroom.addDevice(AC);
        deviceAPI.registerDevice(AC);
        Device AC1 = DeviceFactory.createDevice(DeviceType.AIR_CONDITIONER, bathroom, "AC1", deviceAPI);
        bathroom.addDevice(AC1);
        deviceAPI.registerDevice(AC1);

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

        Device co2Sensor = DeviceFactory.createSensor(SensorType.CO2, livingRoom, "СO2 sensor");
        deviceAPI.registerDevice(co2Sensor);
        livingRoom.addDevice(co2Sensor);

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
