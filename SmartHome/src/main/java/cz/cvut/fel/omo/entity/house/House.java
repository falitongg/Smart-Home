package cz.cvut.fel.omo.entity.house;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class House {


    private final List<Floor> floors;


    public House() {
        this.floors = new ArrayList<>();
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
