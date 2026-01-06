package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.sensor.AbstractSensor;
import cz.cvut.fel.omo.entity.devices.sensor.HumiditySensor;
import cz.cvut.fel.omo.entity.devices.sensor.NoiseSensor;
import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Factory Method Pattern for creating devices.
 * Centralizes device creation logic.
 */
public class DeviceFactory {

    private static int devicerIdCounter = 0;

    /**
     * Creates device based on DeviceType.
     * @param type Device type
     * @param location Room where device is located
     * @param name Device name
     * @return Device instance
     */
    public static Device createDevice(DeviceType type, Room location, String name) {
        int id = devicerIdCounter++;
        DeviceState initialState = DeviceState.OFF;

        return switch (type) {
            case FRIDGE -> new Fridge(id, location, name, initialState);
            case SMART_WINDOW -> new SmartWindow(id, location, name, initialState);
            case AIR_CONDITIONER -> new AirConditioner(id, location, name, initialState);
            case BLINDS -> new Blinds(id, location, name, initialState);
            case STOVE -> new Stove(id, location, name, initialState);
            case CIRCUIT_BREAKER -> new CircuitBreaker(id, location, name, initialState);
            case CD_PLAYER -> new CDplayer(id, location, name, initialState);
            case WASHING_MACHINE -> new WashingMachine(id, location, name, initialState);
            default -> throw new IllegalArgumentException("Unknown device type: " + type);
        };
    }

    public static AbstractSensor createSensor(SensorType sensorType, Room location, String name) {
        int id = devicerIdCounter++;
        DeviceState initialState = DeviceState.ON;

        return switch (sensorType){
            case HUMIDITY -> new HumiditySensor(id, location, name, initialState);
            case NOISE -> new NoiseSensor(id, location, name, initialState);
            case WIND -> null;
            case TEMPERATURE -> null;
        };
    }
}
