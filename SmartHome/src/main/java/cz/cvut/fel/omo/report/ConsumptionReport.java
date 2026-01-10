package cz.cvut.fel.omo.report;

import cz.cvut.fel.omo.entity.devices.ConsumptionStats;
import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.DeviceAPI;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;

import java.util.Collection;
import java.util.List;

public class ConsumptionReport extends Report {

    private final DeviceAPI deviceAPI;

    public ConsumptionReport(DeviceAPI deviceAPI) {
        this.deviceAPI = deviceAPI;
    }

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== CONSUMPTION REPORT ===\n\n");

        deviceAPI.getDevices().forEach(device ->
                appendDeviceConsumption(sb, device)
        );

        appendTotalConsumption(sb);

        return sb.toString();
    }

    private void appendDeviceConsumption(StringBuilder sb, Device device) {
        sb.append("Device: ")
                .append(device.getName())
                .append(" (")
                .append(device.getType())
                .append(", ")
                .append(device.getLocation().getType())
                .append(")\n");

        ConsumptionStats stats = device.getConsumption();
        boolean hasConsumption = false;

        for (ConsumptionType type : ConsumptionType.values()) {
            double amount = stats.getConsumptionByType(type);
            if (amount > 0) {
                sb.append("  ")
                        .append(type)
                        .append(": ")
                        .append(String.format("%.2f", amount))
                        .append("\n");
                hasConsumption = true;
            }
        }

        if (!hasConsumption) {
            sb.append("  No consumption recorded\n");
        }

        sb.append("\n");
    }

    private void appendTotalConsumption(StringBuilder sb) {
        double totalElectricity = 0;
        double totalGas = 0;
        double totalWater = 0;

        for (Device device : deviceAPI.getDevices()) {
            ConsumptionStats stats = device.getConsumption();
            totalElectricity += stats.getElectricity();
            totalGas += stats.getGas();
            totalWater += stats.getWater();
        }

        sb.append("--- TOTAL HOUSE CONSUMPTION ---\n");
        sb.append("Electricity: ")
                .append(String.format("%.2f", totalElectricity))
                .append("\n");

        sb.append("Gas: ")
                .append(String.format("%.2f", totalGas))
                .append("\n");

        sb.append("Water: ")
                .append(String.format("%.2f", totalWater))
                .append("\n");
    }
}
