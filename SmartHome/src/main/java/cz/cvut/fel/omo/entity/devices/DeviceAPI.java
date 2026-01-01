package cz.cvut.fel.omo.entity.devices;

import cz.cvut.fel.omo.entity.devices.util.DeviceState;

import java.util.ArrayList;
import java.util.List;

public class DeviceAPI {
    private List<Device> devices;

    public DeviceAPI() {
        this.devices = new ArrayList<>();
    }

    public ConsumptionStats getConsumptionStats(Device device) {
        return null;
    }

    public void repair(Device device) {
        device.setState(DeviceState.WORKING);
    }

    public void turnOff(Device device) {
        device.setState(DeviceState.OFF);
    }

    public void turnOn(Device device) {
        device.setState(DeviceState.ON);
    }

    public void updateConsumptionStats(ConsumptionStats consumptionStats, Device device) {

    }


}
