package cz.cvut.fel.omo.entity.devices.state;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

public class OnDeviceState extends AbstractDeviceState {

    public OnDeviceState(Device device) {
        super(device);
    }

    @Override
    public boolean canBeUsed(){
        return true;
    }

    @Override
    public boolean canBeTurnedOff(){
        return true;
    }

    @Override
    public void onUse(HouseholdMember member){
        device.setCurrentUser(member);
        changeToState(DeviceState.WORKING);
    }

    @Override
    public void onTurnOff() {
        changeToState(DeviceState.OFF);
    }
}
