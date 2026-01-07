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

    private static final Random random = new Random();

    public WindSensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.WIND);

        setMinThreshold(0.0);
        setMaxThreshold(15.0);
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
        double windSpeed = Math.abs(random.nextGaussian() * 5.0);

        //TODO STORM EVENT
        // 5% chance of storm (15-25 m/s)
        if (random.nextDouble() < 0.05) {
            windSpeed = 15.0 + random.nextDouble() * 10.0;
        }

        return windSpeed;
    }
}
