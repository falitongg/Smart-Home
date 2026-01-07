package cz.cvut.fel.omo.entity.house;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents smart home building structure.
 * Uses Singleton pattern to ensure only one house instance exists.
 */
public class House {

    private static House instance;
    private final List<Floor> floors;

    /**
     * Private constructor for Singleton pattern.
     */
    private House() {
        this.floors = new ArrayList<>();
    }

    /**
     * Gets single instance of House (Singleton pattern).
     * Creates new instance if none exists.
     * @return House instance
     */
    public static House getInstance() {
        if (instance == null) {
            instance = new House();
        }
        return instance;
    }

    /**
     * Adds floor to the house.
     * @param floor Floor to add
     */
    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    /**
     * Gets all floors in the house.
     * @return Unmodifiable list of floors
     */
    public List<Floor> getFloors() {
        return Collections.unmodifiableList(floors);
    }
}
