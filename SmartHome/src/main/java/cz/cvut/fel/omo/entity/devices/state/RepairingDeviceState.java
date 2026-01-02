package cz.cvut.fel.omo.entity.devices.state;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;

public class RepairingDeviceState extends AbstractDeviceState {

    public RepairingDeviceState(Device device) {
        super(device);
    }

    @Override
    public void onFinishRepair() {
        changeToState(DeviceState.OFF);
    }
}
