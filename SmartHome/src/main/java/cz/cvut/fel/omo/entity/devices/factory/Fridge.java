package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Refrigerator device.
 * Consumes electricity continuously when ON.
 */
public class Fridge extends Device {
    public Fridge(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, DeviceType.FRIDGE);
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.05);
    }
}
