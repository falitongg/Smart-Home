package cz.cvut.fel.omo.report;

import cz.cvut.fel.omo.entity.devices.Device;

import java.util.List;

public class ConsumptionReport extends Report {
    private List<Device> devices;


    @Override
    public String generateReport() {
        return "Consumption Report";
    }
}
