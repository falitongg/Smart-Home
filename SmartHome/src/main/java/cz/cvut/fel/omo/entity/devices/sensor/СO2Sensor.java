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

    private static final Random random = new Random();

    public СO2Sensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.CO2);
        setMinThreshold(0.0);
        setMaxThreshold(1000.0);
    }

    /**
     * Measures CO2 concentration.
     * - 90% chance: normal room (400–800 ppm)
     * - 10% chance: bad air quality spike (1000–2000 ppm)
     */
    @Override
    protected double performMeasurement() {
        // 10 % chance of bad air
        if (random.nextDouble() < 0.10) {
            return 1000 + random.nextDouble() * 1000; // 1000–2000 ppm
        }

        // normal conditions
        return 400 + random.nextGaussian() * 100; // cca 300–600 ppm
    }
}
