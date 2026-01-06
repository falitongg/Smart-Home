package cz.cvut.fel.omo.entity.devices;

import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

public abstract class DeviceWithContent extends Device {
    /**
     * Indicates whether device currently has content.
     */
    protected boolean hasContent;

    public DeviceWithContent(int id, Room location, String name, DeviceState state, DeviceType type, boolean hasContent) {
        super(id, location, name, state, type);
        this.hasContent = false;
    }

    /**
     * Adds content to device.
     * Example: Fill fridge with food, load washing machine with clothes.
     */
    public void addContent() {
        this.hasContent = true;
        System.out.println(getName() + ": Content added");
    }

    /**
     * Removes content from device.
     * Example: Take food from fridge, unload washing machine.
     */
    public void removeContent() {
        this.hasContent = false;
        System.out.println(getName() + ": Content removed");
    }

    /**
     * Checks if device has content.
     */
    public boolean hasContent() {
        return hasContent;
    }

    /**
     * Sets content state directly.
     */
    public void setHasContent(boolean hasContent) {
        this.hasContent = hasContent;
    }
}
