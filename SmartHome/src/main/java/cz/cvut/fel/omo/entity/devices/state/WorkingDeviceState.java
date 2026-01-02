package cz.cvut.fel.omo.entity.devices.state;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

public class WorkingDeviceState extends AbstractDeviceState {

    public WorkingDeviceState(Device device) {
        super(device);
    }

    @Override
    public boolean canBeUsed() {
        return false;
    }

    @Override
    public void onStopUsing(HouseholdMember member) {
        if (device.getCurrentUser() != member) throw new IllegalStateException("Only current user can stop using device");
        device.setCurrentUser(null);
        device.setDeviceStateEnum(DeviceState.ON);
    }
}
