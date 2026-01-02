package cz.cvut.fel.omo.entity.devices.state;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.DeviceStateHandler;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

public abstract class AbstractDeviceState implements DeviceStateHandler {
    protected static Device device;

    protected AbstractDeviceState(Device device) {
        this.device = device;
    }

    //Flyweight pattern - reusing existing device states
    protected void changeToState(DeviceState targetState) {
        device.setCurrentStateHandler(getStateHandler(targetState));
        device.setDeviceStateEnum(targetState);
    }

    private DeviceStateHandler getStateHandler(DeviceState targetState) {
        return switch (targetState) {
            case OFF -> device.getOffState();
            case ON -> device.getOnState();
            case WORKING -> device.getWorkingState();
            case BROKEN -> device.getBrokenState();
            case REPAIRING -> device.getRepairingState();
        };
    }

    @Override
    public boolean canBeTurnedOff() {
        return false;
    }

    @Override
    public boolean canBeUsed() {
        return false;
    }

    @Override
    public boolean canBeTurnedOn() {
        return false;
    }

    @Override
    public boolean canBeRepaired() {
        return false;
    }

    @Override
    public void onUse(HouseholdMember member) {
        throw new IllegalStateException("Cannot be called in current state");
    }

    @Override
    public void onStopUsing(HouseholdMember member) {
        throw new IllegalStateException("Cannot be called in current state");
    }

    @Override
    public void onTurnOn() {
        throw new IllegalStateException("Cannot be called in current state");
    }

    @Override
    public void onTurnOff() {
        throw new IllegalStateException("Cannot be called in current state");
    }

    @Override
    public void onBreak() {
        changeToState(DeviceState.BROKEN);
    }

    @Override
    public void onStartRepair() {
        throw new IllegalStateException("Cannot be called in current state");
    }

    @Override
    public void onFinishRepair() {
        throw new IllegalStateException("Cannot be called in current state");
    }
}
