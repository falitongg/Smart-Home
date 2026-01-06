package cz.cvut.fel.omo.entity.devices.sensor;

import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

import java.util.Random;

/**
 * Humidity sensor - measures relative humidity (%).
 * Critical values: < 30% (too dry), > 80% (mold risk/leak).
 */
public class HumiditySensor extends AbstractSensor {

    private static final Random random = new Random();

    public HumiditySensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.HUMIDITY);

        setMinThreshold(30.0);
        setMaxThreshold(80.0);
    }

    @Override
    protected double performMeasurement() {
        /**
         * Generates realistic humidity value using Gaussian (normal) distribution.
         * Mean: 45% (typical indoor humidity)
         * Standard deviation: 10%
         * ~68% of values fall within 35-55%
         * Extreme values trigger events only occasionally
         */
        double baseHumidity = 45.0 + random.nextGaussian() * 10.0;

        // Clamp to valid range [0-100%]:
        // - If < 0 → set to 0
        // - If > 100 → set to 100
        // - Otherwise → keep original value
        return Math.max(0.0, Math.min(100.0, baseHumidity));
    }
}
