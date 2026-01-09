package cz.cvut.fel.omo.entity.devices.sensor;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.sensor.util.SensorType;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.event.EventManager;
import cz.cvut.fel.omo.event.EventType;

/**
 * Abstract base class for all sensors.
 * Uses Template Method Pattern for measurement logic.
 * Subclasses implement performMeasurement() to provide specific sensor logic.
 */
public abstract class AbstractSensor extends Device {

    private final SensorType sensorType;

    /**
     * Current measured value.
     */
    protected double currentValue;

    /**
     * Threshold values for generating events.
     */
    protected double minThreshold;
    protected double maxThreshold;

    /**
     * Creates sensor with specified type.
     * All sensors consume minimal electricity (0.001 per tick).
     * @param id Sensor ID
     * @param location Room where sensor is installed
     * @param name Sensor name
     * @param deviceStateEnum Initial state
     * @param sensorType Type of sensor
     */
    public AbstractSensor(int id, Room location, String name,
                          DeviceState deviceStateEnum, SensorType sensorType) {
        super(id, location, name, deviceStateEnum, DeviceType.SENSOR);
        this.sensorType = sensorType;
        this.currentValue = 0.0;
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.001);
    }

    /**
     * Template Method: performs measurement if sensor is ON or WORKING.
     * Calls abstract performMeasurement() implemented by subclasses.
     */
    public final void measure(){
        if (getDeviceStateEnum() != DeviceState.ON &&
                getDeviceStateEnum() != DeviceState.WORKING){
            return;
        }

        currentValue = performMeasurement();
    }

    /**
     * Abstract method for specific sensor measurement logic.
     * Implemented by subclasses (HumiditySensor, TemperatureSensor, etc.).
     * @return Measured value
     */
    protected abstract double performMeasurement();

    /**
     * Checks measured value and generates events if critical.
     * TODO: Implement event generation.
     */
    protected void checkStatus(){
        if (currentValue < minThreshold){
            // TODO: Event generation
            System.out.println(getName() + ": Low " + sensorType + " - " + currentValue);
        }
        else if (currentValue > maxThreshold){
            // TODO: Event generation
            System.out.println(getName() + ": High " + sensorType + " - " + currentValue);
        }
    }
    @Override
    public void eventOccuired() {
        EventManager em = EventManager.getInstance();
        if (currentValue < minThreshold || currentValue > maxThreshold) {
            EventType type = null;
            switch (getSensorType()) {
                case TEMPERATURE -> type = EventType.TEMPERATURE_ALERT;
                case HUMIDITY -> type = EventType.WATER_LEAK;
                case WIND -> type = EventType.WIND_ALERT;
                case NOISE -> type = EventType.NOISE_ALERT;
            }
        }
    }

    /**
     * Gets sensor type.
     * @return Sensor type
     */
    public SensorType getSensorType() {
        return sensorType;
    }

    /**
     * Gets current measured value.
     * @return Current value
     */
    public double getCurrentValue() {
        return currentValue;
    }

    /**
     * Gets minimum threshold.
     * @return Min threshold
     */
    public double getMinThreshold() {
        return minThreshold;
    }

    /**
     * Gets maximum threshold.
     * @return Max threshold
     */
    public double getMaxThreshold() {
        return maxThreshold;
    }

    /**
     * Sets minimum threshold for event generation.
     * @param minThreshold Min threshold value
     */
    public void setMinThreshold(double minThreshold) {
        this.minThreshold = minThreshold;
    }

    /**
     * Sets maximum threshold for event generation.
     * @param maxThreshold Max threshold value
     */
    public void setMaxThreshold(double maxThreshold) {
        this.maxThreshold = maxThreshold;
    }
}
