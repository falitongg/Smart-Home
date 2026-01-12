package cz.cvut.fel.omo;


import cz.cvut.fel.omo.event.EventManager;
import cz.cvut.fel.omo.report.ActivityAndUsageReport;
import cz.cvut.fel.omo.report.ConsumptionReport;
import cz.cvut.fel.omo.report.EventReport;
import cz.cvut.fel.omo.report.HouseConfigurationReport;

public class Main {
    public static void main(String[] args) {
        SimulationConfig config = new SimulationConfig();

        Simulation simulation = config.createSimulation();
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
        System.out.println(reportHouseconf.generateReport());
        System.out.println(reportActivity.generateReport());
        System.out.println(reportEvent.generateReport());
        System.out.println(reportConsumption.generateReport());


    }
}
