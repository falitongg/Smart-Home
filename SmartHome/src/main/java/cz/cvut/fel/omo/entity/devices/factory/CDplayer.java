package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.DeviceWithContent;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * CD Player device.
 * Plays CDs (content).
 */
public class CDplayer extends DeviceWithContent {

    public CDplayer(int id, Room location, String name, DeviceState state) {
        super(id, location, name, state, DeviceType.CD_PLAYER);
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.03);
        this.hasContent = true;
    }


}
