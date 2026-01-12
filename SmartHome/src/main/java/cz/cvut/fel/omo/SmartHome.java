package cz.cvut.fel.omo;


import cz.cvut.fel.omo.event.EventManager;
import cz.cvut.fel.omo.report.ActivityAndUsageReport;
import cz.cvut.fel.omo.report.ConsumptionReport;
import cz.cvut.fel.omo.report.EventReport;
import cz.cvut.fel.omo.report.HouseConfigurationReport;

public class SmartHome {
    public static void main(String[] args) {
        new SimulationRunner("config/simulation.json").run(100);
    }
}
