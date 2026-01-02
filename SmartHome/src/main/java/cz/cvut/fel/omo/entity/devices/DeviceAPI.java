package cz.cvut.fel.omo.entity.devices;

import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.HouseholdMember;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
//TODO ДОБАВИТЬ ЛОГГИНГ
//FACADE
public class DeviceAPI {
    private final List<Device> devices;

    public DeviceAPI() {
        this.devices = new ArrayList<>();
    }



    public void registerDevice(Device device) {
        devices.add(device);
    }

    public List<Device> getDevices() {
        return Collections.unmodifiableList(devices);
    }

    //StreamAPI
    public Device getDevice(int id) {
        return devices.stream()
                .filter(device -> device.getId() == id)
                .findFirst().orElse(null);
    }

    public boolean use(Device device, HouseholdMember member) {
        //validation
        if (device == null || member == null) return false;

        if (!device.canBeUsed()) return false;

        device.performUse(member);
        //start consumption
        return true;
    }

    public void stopUsing(Device device, HouseholdMember member) {
        if (device == null || member == null) return;
        device.performStopUsing(member);
        //stop consumption
    }

    public boolean turnOn(Device device){
        if (device == null) return false;
        if (!device.canBeTurnedOn()) return false;
        device.performTurnOn();
        return true;
    }

    public boolean turnOff(Device device){
        if (device == null) return false;
        if (!device.canBeTurnedOff()) return false;
        device.performTurnOff();
        return true;
    }

    public boolean repair(Device device, HouseholdMember member){
        if (device == null || member == null) return false;
        if (!device.canBeRepaired()) return false;
        device.performStartRepair();
        //TODO несколько тиков займет
        device.performFinishRepair();
        return true;
    }

    //TODO overloading by HHM member
    public void breakDevice(Device device){
        if (device == null) return;

        device.performBreak();
        //TODO логгирование кто сломал, если ктото был

        //TODO логика уведомления
    }

    public void turnOffAllDevices(){
        for (Device device : devices) {
            if (device.canBeTurnedOff()){
                turnOff(device);
            }
        }
    }

    //StreamAPI
    public void turnOffAllDevices(Room room){
        devices.stream()
                .filter(device -> device.getLocation().equals(room))
                .forEach(device -> {
                    if (device.canBeTurnedOff()){
                    turnOff(device);
                }});
    }




}
