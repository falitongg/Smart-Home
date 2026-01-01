package cz.cvut.fel.omo.entity.people;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.util.ActivityState;
import cz.cvut.fel.omo.entity.people.util.Permission;
import cz.cvut.fel.omo.entity.sport.SportsEquipment;

import java.util.*;

public class HouseholdMember {
    private final String name;
    private final Role role;
    private Room currentRoom;
    private ActivityState state;

    private final Map<Device, Integer> deviceUsageCount;
    private final Map<SportsEquipment, Integer> equipmentUsageCount;

    public HouseholdMember(String name, Role role, Room initialRoom) {
        this.name = name;
        this.role = role;
        this.currentRoom = initialRoom;
        this.state = ActivityState.IDLE;

        this.deviceUsageCount = new HashMap<>();
        this.equipmentUsageCount = new HashMap<>();

        initialRoom.addHouseholdMember(this);
    }

    //TODO
    public boolean canPerform(Device device, Permission permission) {
        return false;
    }

    //TODO
    public Set<Permission> getPermissions(Device device) {
        return null;
    }

    public void moveTo(Room room) {
        currentRoom = room;
    }

    public void use(Device device) {
        usedDevices.add(device);
    }

    public void use(SportsEquipment sportsEquipment) {
        usedSportsEquipments.add(sportsEquipment);
    }

    public String getName() {
        return name;
    }1
}
