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
        this.hasContent = false; // Starts without CD
    }

    /**
     * Inserts CD into player.
     */
    public void insertCD() {
        addContent();
    }

    /**
     * Ejects CD from player.
     */
    public void ejectCD() {
        removeContent();
    }

    /**
     * Checks if player can play music.
     * Requires CD inserted and device ON.
     * @return true if can play
     */
    public boolean canPlay() {
        return hasContent() && getDeviceStateEnum() == DeviceState.ON;
    }
}
