package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.DeviceWithContent;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Washing machine device.
 * Consumes electricity and water when WORKING.
 * Processes clothes (content).
 */
public class WashingMachine extends DeviceWithContent {

    public WashingMachine(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, DeviceType.WASHING_MACHINE);
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.2);
        consumptionPerTick.put(ConsumptionType.WATER, 5.0);
        this.hasContent = false; // Starts empty
    }

    /**
     * Loads dirty clothes into machine.
     */
    public void loadClothes() {
        addContent();
    }

    /**
     * Unloads clean clothes from machine.
     */
    public void unloadClothes() {
        removeContent();
    }

    /**
     * Checks if washing can start.
     * Requires clothes loaded and device ON.
     * @return true if can start washing
     */
    public boolean canStartWashing() {
        return hasContent() && getDeviceStateEnum() == DeviceState.ON;
    }
}
