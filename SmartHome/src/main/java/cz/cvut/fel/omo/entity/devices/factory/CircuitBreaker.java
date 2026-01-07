package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Circuit breaker device.
 * Does not consume resources.
 */
public class CircuitBreaker extends Device {

    public CircuitBreaker(int id, Room location, String name, DeviceState state) {
        super(id, location, name, state, DeviceType.CIRCUIT_BREAKER);
        // Consumes nothing
    }
}
