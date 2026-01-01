package cz.cvut.fel.omo.entity.sport;

import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

import java.util.ArrayList;
import java.util.List;

public class SportsEquipment {
    private int amountAvailable;
    private Room location;
    private SportsEquipmentType type;
    private List<HouseholdMember> users;

    public SportsEquipment(Room location, SportsEquipmentType type, int amountAvailable) {
        this.location = location;
        this.type = type;
        this.users = new ArrayList<>();
        this.amountAvailable = amountAvailable;
    }

    public SportsEquipment(SportsEquipmentType type){
        this.type = type;
    };

    public SportsEquipmentType getType() {
        return type;
    }

    public boolean isAvailable() {
        return amountAvailable > 0;
    }

    public void releaseEquipment(HouseholdMember member) {
        users.remove(member);
    }

    public boolean useEquipment(HouseholdMember member) {
        users.add(member);
    }

    public List<HouseholdMember> getCurrentUsers() {
        return users;
    }
}
