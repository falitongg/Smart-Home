package cz.cvut.fel.omo.entity.sport;

import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SportsEquipment {
    private final SportsEquipmentType type;
    private final Room location;
    private final int totalAmount;
    private int amountAvailable;
    private final List<HouseholdMember> currentUsers;

    public SportsEquipment(Room location, SportsEquipmentType type, int totalAmount) {
        this.type = type;
        this.location = location;
        this.totalAmount = totalAmount;
        this.amountAvailable = totalAmount;
        this.currentUsers = new ArrayList<>();
    }

    public SportsEquipmentType getType() {
        return type;
    }

    public boolean isAvailable() {
        return amountAvailable > 0;
    }

    public void releaseEquipment(HouseholdMember member) {
        if (!currentUsers.remove(member)) {
            throw new IllegalStateException(
                    "Bug: " + member.getName() + " is not using " + type
            );
        }
        amountAvailable++;
    }

    public boolean useEquipment(HouseholdMember member) {
        if (!isAvailable()) {
            return false;
        }
        currentUsers.add(member);
        amountAvailable--;
        return true;
    }

    public List<HouseholdMember> getCurrentUsers() {
        return Collections.unmodifiableList(currentUsers);
    }

    public Room getLocation() {
        return location;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public int getAmountAvailable() {
        return amountAvailable;
    }
}
