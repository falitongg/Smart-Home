package cz.cvut.fel.omo.entity.devices;

import cz.cvut.fel.omo.entity.devices.factory.Fridge;
import cz.cvut.fel.omo.entity.devices.state.WorkingDeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.HouseholdMember;
import cz.cvut.fel.omo.event.EventManager;
import cz.cvut.fel.omo.event.EventType;

/**
 * Abstract base class for devices that can contain items.
 * Examples: Fridge (food), WashingMachine (clothes), CdPlayer (CDs).
 * Provides common functionality for managing content state.
 */
public abstract class DeviceWithContent extends Device {

    /**
     * Indicates whether device currently has content.
     */
    protected boolean hasContent;
    /**
     * Creates new DeviceWithContent instance.
     * Content is initially empty (hasContent = false).
     * @param id Unique device identifier
     * @param location Room where device is located
     * @param name Device name
     * @param state Initial device state
     * @param type Device type
     */
    public DeviceWithContent(int id, Room location, String name, DeviceState state, DeviceType type) {
        super(id, location, name, state, type);
        this.hasContent = true;
    }

    /**
     * Adds content to device.
     * Sets hasContent flag to true.
     * Example: Fill fridge with food, load washing machine with clothes.
     */
    public void addContent() {
        this.hasContent = true;
        System.out.println(getName() + ": Content added");
    }

    /**
     * Removes content from device.
     * Sets hasContent flag to false.
     * Example: Take food from fridge, unload washing machine.
     */
    public void removeContent() {
        this.hasContent = false;
        System.out.println(getName() + ": Content removed");
    }

    /**
     * Checks if device currently has content.
     * @return true if device has content, false otherwise
     */
    public boolean hasContent() {
        return hasContent;
    }

    /**
     * Sets content state directly.
     * @param hasContent New content state (true = has content, false = empty)
     */
    public void setHasContent(boolean hasContent) {
        this.hasContent = hasContent;
    }

    @Override
    public void eventOccuired() {
        EventManager em = EventManager.getInstance();
        if(getDeviceStateEnum() == DeviceState.WORKING || getDeviceStateEnum() == DeviceState.ON){
            if(Math.random() < 0.10){
                    em.generateEvent(this, this, EventType.DEVICE_MALFUNCTION);
                return;
            }
           if(Math.random() < 0.1){
                removeContent();
                if(this instanceof Fridge){
                    em.generateEvent(this, this, EventType.FOOD_EMPTY);
                }
                else {
                    em.generateEvent(this, this, EventType.CDS_ENDED);
                }
           }
        }
    }
}
