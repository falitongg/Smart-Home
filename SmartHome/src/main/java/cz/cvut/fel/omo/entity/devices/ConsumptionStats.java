package cz.cvut.fel.omo.entity.devices;

import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;

import java.util.Map;
import java.util.Timer;

public class ConsumptionStats {
    private double electricity;
    private double gas;
    private double water;
    private Timer period;

    public ConsumptionStats() {
        this.electricity = 0;
        this.gas = 0;
        this.water = 0;
    }

    public void addConsumptionStats(ConsumptionType consumptionType, double amount) {

    }

    public Map<ConsumptionType, Double> getAllConsumptionStats() {
        return null;
    }

    public double getConsumption(ConsumptionType consumptionType) {
        return 0;
    }

    public void resetConsumptionStats() {
        this.electricity = 0;
        this.gas = 0;
        this.water = 0;
    }

}
