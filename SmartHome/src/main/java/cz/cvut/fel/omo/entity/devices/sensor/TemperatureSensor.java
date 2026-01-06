package cz.cvut.fel.omo.entity.devices.sensor;

import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.house.Room;

import java.util.Random;

/**
 * Temperature sensor - measures air temperature (°C).
 * Critical values: < 10°C (too cold), > 30°C (too hot).
 */
public class TemperatureSensor extends AbstractSensor {

    private static final Random random = new Random();

    public TemperatureSensor(int id, Room location, String name, DeviceState deviceStateEnum, SensorType sensorType) {
        super(id, location, name, deviceStateEnum, sensorType);

        setMinThreshold(10.0);
        setMaxThreshold(30.0);


    }

    @Override
    protected double performMeasurement() {
        // Gaussian: mean=22°C, std dev=2°C (comfortable room temperature)
        double baseTemp = 22.0 + random.nextGaussian() * 2.0;
        return baseTemp;
    }
}
