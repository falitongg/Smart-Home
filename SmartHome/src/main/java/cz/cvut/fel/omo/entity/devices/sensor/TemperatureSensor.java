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

    private static final double MIN_TEMPERATURE_THRESHOLD = 10.0;
    private static final double MAX_TEMPERATURE_THRESHOLD = 30.0;
    private static final double MEAN_TEMPERATURE = 24.0;
    private static final double TEMPERATURE_STD_DEV = 4.0;


    private static final Random random = new Random();

    public TemperatureSensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.TEMPERATURE);

        setMinThreshold(MIN_TEMPERATURE_THRESHOLD);
        setMaxThreshold(MAX_TEMPERATURE_THRESHOLD);


    }

    /**
     * Measures room temperature using Gaussian distribution.
     * Mean: 24°C (comfortable room temperature)
     * Standard deviation: 4°C
     * @return Temperature in Celsius
     */
    @Override
    protected double performMeasurement() {
        double baseTemp = MEAN_TEMPERATURE + random.nextGaussian() * TEMPERATURE_STD_DEV;
        return baseTemp;
    }
}
