package cz.cvut.fel.omo.entity.devices.sensor;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

public class Sensor extends Device {
    private SensorType sensorType;

    public Sensor(int id, Room location, boolean mayContainContent, String name, DeviceState state, DeviceType type, SensorType sensorType) {
        super(id, location, mayContainContent, name, state, type);
        this.sensorType = sensorType;
    }

    //я не помню че это вообще у нас может делать
    public void getStatus(){
        System.out.println("status");
    }

    public int measure(){
        return 0;
    }
}
