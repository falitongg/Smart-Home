package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.DeviceWithContent;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

/**
 * Refrigerator device.
 * Consumes electricity continuously when ON.
 * Stores food (content).
 */
public class Fridge extends DeviceWithContent {

    public Fridge(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, DeviceType.FRIDGE);
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.05);
        this.hasContent = true; // Starts with food
    }

    /**
     * Refills fridge with food.
     */
    public void refillFood() {
        addContent();
        System.out.println(getName() + ": Fridge refilled with food");
    }


    /**
     * Checks if food is available.
     * @return true if fridge has food
     */
    public boolean hasFoodAvailable() {
        return hasContent();
    }
}
