package cz.cvut.fel.omo.entity.devices.state;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;

public class BrokenDeviceState extends AbstractDeviceState {

    public BrokenDeviceState(Device device) {
        super(device);
    }

    @Override
    public boolean canBeRepaired() {
        return true;
    }

    @Override
    public void onStartRepair() {
        changeToState(DeviceState.REPAIRING);
    }

    @Override
    public void onBreak() {

    }
}
