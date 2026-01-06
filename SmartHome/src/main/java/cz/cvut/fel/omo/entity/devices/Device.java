package cz.cvut.fel.omo.entity.devices;

import cz.cvut.fel.omo.entity.devices.state.*;
import cz.cvut.fel.omo.entity.devices.util.DeviceStateHandler;
import cz.cvut.fel.omo.entity.devices.util.enums.ConsumptionType;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.entity.people.HouseholdMember;
import cz.cvut.fel.omo.entity.people.util.Permission;
import cz.cvut.fel.omo.entity.people.util.RoleName;
import cz.cvut.fel.omo.event.*;

import java.util.*;

import static cz.cvut.fel.omo.entity.people.util.RoleName.DAD;
import static cz.cvut.fel.omo.entity.people.util.RoleName.MOM;

public class Device implements EventSource, EventHandler {
    //identification
    private final int id;
    private final String name;
    private final DeviceType type;

    //location
    private final Room location;

    //State Pattern + Flyweight Pattern
    private final DeviceStateHandler offState;
    private final DeviceStateHandler onState;
    private final DeviceStateHandler workingState;
    private final DeviceStateHandler brokenState;
    private final DeviceStateHandler repairingState;

    private DeviceStateHandler currentStateHandler;
    private DeviceState deviceStateEnum;

    //Statistics

    /**
     * Consumption per simulation tick.
     * Initialized in subclass constructors.
     */
    protected final Map<ConsumptionType, Double> consumptionPerTick;

    private final ConsumptionStats consumption;
    private final List<Event> happenedEvents;

    //Content emulation
    private boolean mayContainContent;

    private HouseholdMember currentUser;

    protected Device(int id, Room location, String name, DeviceState deviceStateEnum, DeviceType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.location = location;

        this.consumptionPerTick = new HashMap<>();

        this.consumption = new ConsumptionStats();
        this.happenedEvents = new ArrayList<>();

        //random state generator
        this.deviceStateEnum = deviceStateEnum;

        //Flyweight
        this.offState = new OffDeviceState(this);
        this.onState = new OnDeviceState(this);
        this.workingState = new WorkingDeviceState(this);
        this.brokenState = new BrokenDeviceState(this);
        this.repairingState = new RepairingDeviceState(this);

        this.currentStateHandler = offState;
    }


    boolean canBeUsed() {
        return currentStateHandler.canBeUsed();
    }

    boolean canBeTurnedOn() {
        return currentStateHandler.canBeTurnedOn();
    }

    boolean canBeTurnedOff() {
        return currentStateHandler.canBeTurnedOff();
    }

    boolean canBeRepaired() {
        return currentStateHandler.canBeRepaired();
    }

    void performUse(HouseholdMember member) {
        currentStateHandler.onUse(member);
    }

    void performStopUsing(HouseholdMember member) {
        currentStateHandler.onStopUsing(member);
    }

    void performTurnOn() {
        currentStateHandler.onTurnOn();
    }

    void performTurnOff() {
        currentStateHandler.onTurnOff();
    }

    void performBreak() {
        currentStateHandler.onBreak();
    }

    void performStartRepair() {
        currentStateHandler.onStartRepair();
    }

    void performFinishRepair() {
        currentStateHandler.onFinishRepair();
    }

    //Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public DeviceType getType() {
        return type;
    }

    public Room getLocation() {
        return location;
    }

    public DeviceStateHandler getOffState() {
        return offState;
    }

    public DeviceStateHandler getOnState() {
        return onState;
    }

    public DeviceStateHandler getWorkingState() {
        return workingState;
    }

    public DeviceStateHandler getBrokenState() {
        return brokenState;
    }

    public DeviceStateHandler getRepairingState() {
        return repairingState;
    }

    public DeviceStateHandler getCurrentStateHandler() {
        return currentStateHandler;
    }

    public DeviceState getDeviceStateEnum() {
        return deviceStateEnum;
    }

    public ConsumptionStats getConsumption() {
        return consumption;
    }

    public List<Event> getHappenedEvents() {
        return happenedEvents;
    }

    public boolean isMayContainContent() {
        return mayContainContent;
    }

    public HouseholdMember getCurrentUser() {
        return currentUser;
    }

    //setters
    public void setCurrentStateHandler(DeviceStateHandler currentStateHandler) {
        this.currentStateHandler = currentStateHandler;
    }

    public void setDeviceStateEnum(DeviceState deviceStateEnum) {
        this.deviceStateEnum = deviceStateEnum;
    }

    public void setMayContainContent(boolean mayContainContent) {
        this.mayContainContent = mayContainContent;
    }

    public void setCurrentUser(HouseholdMember currentUser) {
        this.currentUser = currentUser;
    }

    @Override
    public boolean canHandle(Event event) {
        return switch (event.getEventType()) {
            case WIND_ALERT -> type == DeviceType.SMART_WINDOW || type == DeviceType.BLINDS;
            case ELECTRICITY_OUTAGE -> type == DeviceType.CIRCUIT_BREAKER;
            case NOISE_ALERT -> type == DeviceType.CD_PLAYER;

            default -> false;
        };
    }

    @Override
    public boolean isAvailable() {
return true;
    }

    @Override
    public int getPriority(Event event) {
        return switch (type) {
            case SMART_WINDOW -> 100;
            case BLINDS -> 90;
            default -> 10;
        };
    }

    @Override
    public void handle(Event event) {

    }

    @Override
    public void generateEvent(EventManager em, Object target) {

    }

    @Override
    public String getSourceName() {
        return getName();
    }

    public void updateConsumption(){
        if (!isConsuming()){
            return;
        }

        consumptionPerTick.forEach((key, amount) -> {
            if (amount > 0){
                consumption.addConsumption(key, amount);
            }
        });
    }

    private boolean isConsuming() {
        return deviceStateEnum == DeviceState.WORKING ||
                deviceStateEnum == DeviceState.ON;
    }
}