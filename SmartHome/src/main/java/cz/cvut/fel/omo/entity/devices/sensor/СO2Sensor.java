package cz.cvut.fel.omo.entity.devices.sensor;

import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.house.Room;

import java.util.Random;

/**
 * CO2 sensor - measures CO2 concentration (ppm).
 * Normal range: 400–800 ppm
 * Critical value: > 1000 ppm (open window).
 */
public class СO2Sensor extends AbstractSensor {

    private static final double MIN_CO2_THRESHOLD = 0.0;
    private static final double MAX_CO2_THRESHOLD = 1000.0;
    private static final double BAD_AIR_PROBABILITY = 0.10;
    private static final double NORMAL_CO2_BASE = 400;
    private static final double CO2_STD_DEV = 100;
    private static final double HIGH_CO2_BASE = 1000;
    private static final double HIGH_CO2_RANGE = 1000;


    private static final Random random = new Random();

    public СO2Sensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.CO2);
        setMinThreshold(MIN_CO2_THRESHOLD);
        setMaxThreshold(MAX_CO2_THRESHOLD);
    }

    /**
     * Measures CO2 concentration.
     * - 90% chance: normal room (400–800 ppm)
     * - 10% chance: bad air quality spike (1000–2000 ppm)
     */
    @Override
    protected double performMeasurement() {
        // 10 % chance of bad air
        if (random.nextDouble() < BAD_AIR_PROBABILITY) {
            return HIGH_CO2_BASE + random.nextDouble() * HIGH_CO2_RANGE; // 1000–2000 ppm
        }

        // normal conditions
        return NORMAL_CO2_BASE + random.nextGaussian() * CO2_STD_DEV; // cca 300–600 ppm
    }
}
