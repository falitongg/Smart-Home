package cz.cvut.fel.omo.entity.devices.sensor;

import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.house.Room;

import java.util.Random;

/**
 * Noise sensor - measures noise level (dB).
 * Critical value: > 85 dB (too loud).
 */
public class NoiseSensor extends AbstractSensor {

    private static final Random random = new Random();

    public NoiseSensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.NOISE);
        setMinThreshold(0.0);
        setMaxThreshold(85.0);
    }

    /**
     * Measures noise level using Gaussian distribution.
     * Mean: 30dB (quiet room baseline)
     * Standard deviation: 5dB
     * Minimum clamped to 20dB.
     * @return Noise level in decibels
     */
    @Override
    protected double performMeasurement() {
        double baseNoise = 30.0 + random.nextGaussian() * 5.0;
        return Math.max(20.0, baseNoise);
    }
}
