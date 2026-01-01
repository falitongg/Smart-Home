package cz.cvut.fel.omo.entity.people;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.util.Permission;
import cz.cvut.fel.omo.entity.sport.SportsEquipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HouseholdMember {
    private Room currentRoom;
    private String name;
    private Role role;
    private List<Device> usedDevices;
    private List<SportsEquipment> usedSportsEquipments;

    public HouseholdMember(Room currentRoom, String name, Role role) {
        this.currentRoom = currentRoom;
        this.name = name;
        this.role = role;
        usedDevices = new ArrayList<>();
        usedSportsEquipments = new ArrayList<>();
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
}
