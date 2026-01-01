package cz.cvut.fel.omo.entity.house;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

//TODO: ПОКА БЕЗ ИТЕРАТОРА ИЛИ ВИЗИТОРА WHATSOEVER

public class House {
    private static House instance;
    private final List<Floor> floors;

    private House() {
        this.floors = new ArrayList<>();
    }

    public static House getInstance() {
        if (instance == null) {
            instance = new House();
        }
        return instance;
    }

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public List<Floor> getFloors() {
        return Collections.unmodifiableList(floors);
    }
}
