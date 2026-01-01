package cz.cvut.fel.omo.entity.devices;

import cz.cvut.fel.omo.entity.devices.util.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.HouseholdMember;
import cz.cvut.fel.omo.entity.people.util.Permission;
import cz.cvut.fel.omo.event.Event;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Device {
    private Set<Permission> allowedActions;
    private ConsumptionStats consumption;
    private List<Event> happenedEvents;
    private int id;
    private Room location;
    private boolean mayContainContent;

    private String name; //may be excess

    private DeviceState state;
    private DeviceType type;

    public Device(int id, Room location, boolean mayContainContent, String name, DeviceState state, DeviceType type) {
        this.allowedActions = new HashSet<>();
        this.consumption = new ConsumptionStats();
        this.happenedEvents = new ArrayList<>();
        this.id = id;
        this.location = location;
        this.mayContainContent = mayContainContent;
        this.name = name;
        this.state = state;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public Room getLocation() {
        return location;
    }

    public void addEvent(Event event) {
        happenedEvents.add(event);
    }

    public List<Event> getHappenedEvents() {
        return happenedEvents;
    }

    public DeviceState getState() {
        return state;
    }

    public boolean isAvailable() {
        return state == DeviceState.ON;
    }

    public String getName() {
        return name;
    }

    public DeviceType getType() {
        return type;
    }

    public void notifyHouseholdMember(HouseholdMember member) {
        System.out.println("notifyHouseholdMember");
    }

    public void performAction(Permission action) {

    }

    public void setState(DeviceState state) {
        this.state = state;
    }
}
