package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

public class DeviceFactory {

    private static int devicerIdCounter = 0;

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
            case SENSOR -> null;

            default -> throw new IllegalArgumentException("Unknown device type: " + type);
        };
    }
}
