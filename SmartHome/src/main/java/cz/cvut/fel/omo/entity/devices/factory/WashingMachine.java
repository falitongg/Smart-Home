package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.DeviceWithContent;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Washing machine device.
 * Consumes electricity and water when WORKING.
 */
public class WashingMachine extends DeviceWithContent {

    public WashingMachine(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, DeviceType.WASHING_MACHINE);

        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.2);
        consumptionPerTick.put(ConsumptionType.WATER, 5.0);

        this.hasContent = false;
    }

    /**
     * Load dirty clothes.
     */
    public void loadClothes() {
        addContent();
    }

    /**
     * Unload clean clothes.
     */
    public void unloadClothes() {
        removeContent();
    }

    /**
     * Can only start washing if has clothes.
     */
    public boolean canStartWashing() {
        return hasContent() && getDeviceStateEnum() == DeviceState.ON;
    }
}