package cz.cvut.fel.omo.report;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

import java.util.List;

public class ActivityAndUsageReport extends Report {
    private List<Device> devices;
    private List<HouseholdMember> householdMembers;
    public ActivityAndUsageReport(List<Device> devices, List<HouseholdMember> householdMembers) {
        this.devices = devices;
        this.householdMembers = householdMembers;
    }
    @Override
    public String generateReport() {
        return "Activity and Usage Report";
    }
}
