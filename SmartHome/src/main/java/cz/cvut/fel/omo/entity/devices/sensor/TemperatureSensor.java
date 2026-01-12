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

    public TemperatureSensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.TEMPERATURE);

        setMinThreshold(10.0);
        setMaxThreshold(30.0);


    }

    /**
     * Measures room temperature using Gaussian distribution.
     * Mean: 22°C (comfortable room temperature)
     * Standard deviation: 2°C
     * @return Temperature in Celsius
     */
    @Override
    protected double performMeasurement() {
        double baseTemp = 24.0 + random.nextGaussian() * 4.0;
        return baseTemp;
    }
}
