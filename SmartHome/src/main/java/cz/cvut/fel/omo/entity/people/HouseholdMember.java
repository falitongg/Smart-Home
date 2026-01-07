package cz.cvut.fel.omo.entity.people;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.DeviceAPI;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.util.ActivityState;
import cz.cvut.fel.omo.entity.people.util.Permission;
import cz.cvut.fel.omo.entity.people.util.RoleName;
import cz.cvut.fel.omo.entity.sport.SportsEquipment;
import cz.cvut.fel.omo.event.*;

import java.util.*;

import static cz.cvut.fel.omo.entity.people.util.RoleName.*;

public class HouseholdMember implements EventHandler, EventSource {
    private final String name;
    private final Role role;
    private Room currentRoom;
    private ActivityState state;

    private final DeviceAPI deviceAPI;

    private final Map<Device, Integer> deviceUsageCount;
    private final Map<SportsEquipment, Integer> sportsEquipmentUsageCount;

    public HouseholdMember(String name, Role role, Room initialRoom, DeviceAPI deviceAPI){
        this.name = name;
        this.role = role;
        this.currentRoom = initialRoom;
        this.state = ActivityState.IDLE;

        this.deviceUsageCount = new HashMap<>();
        this.sportsEquipmentUsageCount = new HashMap<>();

        this.deviceAPI = deviceAPI; //dependency injection

        initialRoom.addHouseholdMember(this);
    }

    //TODO добавить вероятность сломать девайс во время использования

    public boolean useDevice(Device device) {
        if (!isAvailable()){
            return false;
        }
        if (!canPerform(device, Permission.USE)){
            return false;
        }

        boolean success = deviceAPI.use(device,this);

        if (success){
            this.state = ActivityState.USING_DEVICE;
            recordDeviceUsage(device);
        }

        return success;
    }


    public void stopUsingDevice(Device device) {
        deviceAPI.stopUsing(device, this);
        this.state = ActivityState.IDLE;
    }

    public boolean turnOnDevice(Device device) {
        if (!canPerform(device, Permission.TURN_ON_OFF)) {
            return false;
        }
        return deviceAPI.turnOn(device);
    }

    public boolean turnOffDevice(Device device) {
        if (!canPerform(device, Permission.TURN_ON_OFF)) {
            return false;
        }
        return deviceAPI.turnOff(device);
    }

    public boolean repairDevice(Device device) {
        if (!canPerform(device, Permission.REPAIR)) {
            return false;
        }
        return deviceAPI.repair(device, this);
    }

    public boolean useSportsEquipment(SportsEquipment sportsEquipment) {
        if (!isAvailable()){
            return false;
        }

        boolean success = sportsEquipment.useEquipment(this);

        if (success){
            this.state = ActivityState.DOING_SPORT;
            recordSportsEquipmentUsage(sportsEquipment);
        }

        return success;
    }

    public void stopUsingSportsEquipment(SportsEquipment sportsEquipment) {
        sportsEquipment.releaseEquipment(this);
        this.state = ActivityState.IDLE;
    }

    private void recordDeviceUsage(Device device) {
        deviceUsageCount.merge(device, 1, Integer::sum);
    }

    private void recordSportsEquipmentUsage(SportsEquipment sportsEquipment) {
        sportsEquipmentUsageCount.merge(sportsEquipment, 1, Integer::sum);
    }

    public boolean canPerform(Device device, Permission permission) {
        return getPermissions(device).contains(permission);
    }

    public Set<Permission> getPermissions(Device device) {
        return role.getAllowedPermissions(device.getType());
    }

    public void moveTo(Room newRoom) {
        if (currentRoom != null) {
            currentRoom.removeHouseholdMember(this);
        }
        this.currentRoom = newRoom;
        newRoom.addHouseholdMember(this);
    }


    public String getName() {
        return name;
    }

    public Map<SportsEquipment, Integer> getSportsEquipmentUsageCount() {
        return Collections.unmodifiableMap(sportsEquipmentUsageCount);
    }

    public Map<Device, Integer> getDeviceUsageCount() {
        return Collections.unmodifiableMap(deviceUsageCount);
    }

    public ActivityState getState() {
        return state;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public Role getRole() {
        return role;
    }

    @Override
    public boolean canHandle(Event event) {
        return switch (event.getEventType()) {
            case BABY_CRYING -> role.getRoleName() == MOM || role.getRoleName() == DAD;
            case WATER_LEAK -> role.getRoleName() == DAD || role.getRoleName() == MOM;
            case PET_HUNGRY -> role.getRoleName() != RoleName.BABY;
            case FOOD_EMPTY -> role.getRoleName() != RoleName.BABY;
            case DEVICE_MALFUNCTION -> role.getRoleName() == DAD;

            default -> false;
        };
    }


    @Override
    public boolean isAvailable() {
       return getState() == ActivityState.IDLE || getState() == ActivityState.WAITING;
    }

    @Override
    public int getPriority(Event event) {
        return switch (role.getRoleName()) {
            case MOM -> 100;
            case DAD -> 90;
            case DAUGHTER -> 50;
            case SON -> 40;
            default -> 10;
        };
    }

    @Override
    public void handle(Event event) {

    }

    @Override
    public void eventOccuired(EventManager em) {
        if (role.getRoleName() == RoleName.BABY) {
            if (Math.random() < 0.25) {
                em.generateEvent(this, this, EventType.BABY_CRYING);
                return;
            }
            }
        if(role.getRoleName() == PET){
            if(Math.random() < 0.10){
                em.generateEvent(this, this, EventType.PET_HUNGRY);
            }
        }

    }

    @Override
    public String getSourceName() {
       return getName();
    }
}
