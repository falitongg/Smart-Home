package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Gas stove device.
 * Consumes primarily gas, minimal electricity for ignition.
 */
public class Stove extends Device {

    public Stove(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, DeviceType.STOVE);
        consumptionPerTick.put(ConsumptionType.GAS, 0.3);
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.01);
    }
}
