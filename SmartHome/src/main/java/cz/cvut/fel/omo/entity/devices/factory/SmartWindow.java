package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Smart window device.
 * Minimal electricity consumption for automation.
 */
public class SmartWindow extends Device {

    public SmartWindow(int id, Room location, String name, DeviceState state) {
        super(id, location, name, state, DeviceType.SMART_WINDOW);
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.005);
    }
}
