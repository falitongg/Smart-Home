package cz.cvut.fel.omo.entity.house;

import cz.cvut.fel.omo.entity.sport.SportsEquipment;
import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.house.util.RoomType;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//TODO: ПОКА БЕЗ ИТЕРАТОРА ИЛИ ВИЗИТОРА WHATSOEVER

public class Room {
    private final List<Device> devices;
    private final List<HouseholdMember> householdMembers;
    private final List<SportsEquipment> sportsEquipments;

    private final RoomType type;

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
        return Collections.unmodifiableList(devices);
    }

    public List<HouseholdMember> getHouseholdMembers() {
        return Collections.unmodifiableList(householdMembers);
    }

    public List<SportsEquipment> getSportsEquipments() {
        return Collections.unmodifiableList(sportsEquipments);
    }

    public RoomType getType() {
        return type;
    }

    public String getName() {
        return type.toString();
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
