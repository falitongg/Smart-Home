package cz.cvut.fel.omo.entity.house;

import java.util.ArrayList;
import java.util.List;

//TODO: ПОКА БЕЗ ИТЕРАТОРА ИЛИ ВИЗИТОРА WHATSOEVER

public class House {
    private List<Floor> floors = new ArrayList<>();

    public House() {}

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public List<Floor> getFloors() {
        return floors;
    }

    public Floor getFloor(int index) {
        return floors.get(index);
    }
}
