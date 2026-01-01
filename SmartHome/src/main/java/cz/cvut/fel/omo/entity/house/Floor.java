package cz.cvut.fel.omo.entity.house;

import java.util.ArrayList;
import java.util.List;

//TODO: ПОКА БЕЗ ИТЕРАТОРА ИЛИ ВИЗИТОРА WHATSOEVER

public class Floor {
    private int level;
    private String name;

    private List<Room> rooms;

    public Floor(int level, String name) {
        this.level = level;
        this.name = name;
        rooms = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public Room getRoom(int index) {
        return rooms.get(index);
    }
}
