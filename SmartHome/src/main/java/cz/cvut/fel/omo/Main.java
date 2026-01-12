package cz.cvut.fel.omo;


import cz.cvut.fel.omo.event.EventManager;
import cz.cvut.fel.omo.report.ActivityAndUsageReport;
import cz.cvut.fel.omo.report.ConsumptionReport;
import cz.cvut.fel.omo.report.EventReport;
import cz.cvut.fel.omo.report.HouseConfigurationReport;

public class Main {
    public static void main(String[] args) {
        SimulationConfig config = new SimulationConfig();

        Simulation simulation =
                config.createSimulationFromJson("config/simulation.json");

        simulation.run(100);


        ActivityAndUsageReport reportActivity =
                new ActivityAndUsageReport(simulation.getPeople());

        HouseConfigurationReport reportHouseconf =
                new HouseConfigurationReport(
                        simulation.getHouse(),
                        simulation.getPeople()
                );
        ConsumptionReport reportConsumption =
                new ConsumptionReport(simulation.getDeviceAPI());
        EventManager em = EventManager.getInstance();
        EventReport reportEvent = new EventReport(em);
        reportEvent.writeToFile("events_report.txt");
        reportConsumption.writeToFile("consumption_report.txt");
        reportActivity.writeToFile("report_activity.txt");
        reportHouseconf.writeToFile("report_houseconf.txt");


    }
}
