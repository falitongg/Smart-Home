package cz.cvut.fel.omo.entity.house;

import cz.cvut.fel.omo.entity.sport.SportsEquipment;
import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.house.util.RoomType;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

import java.util.ArrayList;
import java.util.List;

//TODO: ПОКА БЕЗ ИТЕРАТОРА ИЛИ ВИЗИТОРА WHATSOEVER

public class Room {
    private List<Device> devices;
    private List<HouseholdMember> householdMembers;
    private List<SportsEquipment> sportsEquipments;

    private RoomType type;

    public Room(RoomType type) {
        this.devices = new ArrayList<>();
        this.householdMembers = new ArrayList<>();
        this.sportsEquipments = new ArrayList<>();
        this.type = type;
    }

    public void addDevice(Device device) {
        devices.add(device);
    }

    public void addHouseholdMember(HouseholdMember householdMember) {
        householdMembers.add(householdMember);
    }

    public void addSportsEquipment(SportsEquipment sportsEquipment) {
        sportsEquipments.add(sportsEquipment);
    }

    public List<Device> getDevices() {
        return devices;
    }

    public List<HouseholdMember> getHouseholdMembers() {
        return householdMembers;
    }

    public List<SportsEquipment> getSportsEquipments() {
        return sportsEquipments;
    }

    public RoomType getType() {
        return type;
    }

    public void removeDevice(Device device) {
        devices.remove(device);
    }

    public void removeHouseholdMember(HouseholdMember householdMember) {
        householdMembers.remove(householdMember);
    }

    public void removeSportsEquipment(SportsEquipment sportsEquipment) {
        sportsEquipments.remove(sportsEquipment);
    }
}
