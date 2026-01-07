package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Motorized blinds device.
 * Minimal electricity consumption.
 */
public class Blinds extends Device {

    public Blinds(int id, Room location, String name, DeviceState state) {
        super(id, location, name, state, DeviceType.BLINDS);
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.002);
    }
}
