package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Air conditioner device.
 * Consumes electricity when running.
 */
public class AirConditioner extends Device {

    public AirConditioner(int id, Room location, String name, DeviceState state) {
        super(id, location, name, state, DeviceType.AIR_CONDITIONER);
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.15);
    }
}
