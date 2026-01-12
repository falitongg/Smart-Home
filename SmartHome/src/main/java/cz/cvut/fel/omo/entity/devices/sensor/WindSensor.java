package cz.cvut.fel.omo.entity.devices.sensor;

import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.house.Room;

import java.util.Random;

/**
 * Wind sensor - measures wind speed (m/s).
 * Installed outside (garden, balcony).
 * Critical value: > 15 m/s (strong wind - close blinds!).
 */
public class WindSensor extends AbstractSensor {

    private static final double MIN_WIND_THRESHOLD = 0.0;
    private static final double MAX_WIND_THRESHOLD = 15.0;
    private static final double WIND_STD_DEV = 5.0;
    private static final double STORM_PROBABILITY = 0.10;
    private static final double STORM_BASE_SPEED = 15.0;
    private static final double STORM_SPEED_RANGE = 10.0;


    private static final Random random = new Random();

    public WindSensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.WIND);

        setMinThreshold(MIN_WIND_THRESHOLD);
        setMaxThreshold(MAX_WIND_THRESHOLD);
    }

    /**
     * Measures wind speed with storm simulation.
     * Normal weather: Gaussian distribution (mean=0m/s, std dev=5m/s)
     * Storm: 5% chance of 15-25 m/s wind speed.
     * @return Wind speed in m/s
     */
    @Override
    protected double performMeasurement() {
        // Gaussian: mean=0m/s, std dev=5m/s (calm weather baseline)
        double windSpeed = Math.abs(random.nextGaussian() * WIND_STD_DEV);

        if (random.nextDouble() < STORM_PROBABILITY) {
            windSpeed = STORM_BASE_SPEED + random.nextDouble() * STORM_SPEED_RANGE;
        }

        return windSpeed;
    }
}
