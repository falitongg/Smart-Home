package cz.cvut.fel.omo.report;

import cz.cvut.fel.omo.entity.house.House;

public class HouseConfigurationReport extends Report {
    private House house;

    @Override
    public String generateReport() {
        return "House Configuration Report";
    }
}
