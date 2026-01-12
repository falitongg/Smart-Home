# SmartHome-omo

//TODO : 
твои паттерны

<details><summary>пример структуры описания паттерна:</summary>

**Účel**:

**Implementace v kódu**:

**Příklad použití:**

**Důvod:**
</details>


# Obsah
 - [Použité design patterny](#použité-design-patterny)
 - [Funkční požadavky](#funk%C4%8Dn%C3%AD-po%C5%BEadavky)
 - [Design patterny](#design-patterny)
 - [Spuštění aplikace](#spuštění-aplikace)
---
# Použité design patterny
 - [Factory Method](#factory-method-pattern)
 - [State](#state-pattern--template-method--flyweight)
 - [Flyweight](#state-pattern--template-method--flyweight)
 - Template Method ([1](#state-pattern--template-method--flyweight)) ([2](#template-method-pattern))
 - [Dependency Injection](#dependency-injection-pattern)
 - [Facade](#facade)
 - Defensive Copy pattern
 
---
# Funkční požadavky
---
# Design patterny



## Factory Method Pattern
**Účel**: <br>
Factory Method Pattern řeší problém vytváření objektů tím, že skrývá konstruktory konkrétních tříd a poskytuje jednotné rozhraní pro jejich vytváření. Pattern centralizuje logiku vytváření objektů na jednom místě.

**Implementace v kódu**:

```java
/**
 * Factory Method Pattern for creating devices.
 * Centralizes device creation logic with auto-incremented IDs.
 */
public class DeviceFactory {

    private static int devicerIdCounter = 0;

    /**
     * Creates device based on DeviceType.
     * Assigns auto-incremented ID and initial OFF state.
     * @param type Device type
     * @param location Room where device is located
     * @param name Device name
     * @return Device instance
     * @throws IllegalArgumentException if device type is unknown
     */
    public static Device createDevice(DeviceType type, Room location, String name, DeviceAPI deviceAPI) {
        int id = devicerIdCounter++;
        DeviceState initialState = DeviceState.OFF;

        return switch (type) {
            case FRIDGE -> new Fridge(id, location, name, initialState);
            case SMART_WINDOW -> new SmartWindow(id, location, name, initialState);
            case AIR_CONDITIONER -> new AirConditioner(id, location, name, initialState);
            case BLINDS -> new Blinds(id, location, name, initialState);
            case STOVE -> new Stove(id, location, name, initialState);
            case CIRCUIT_BREAKER -> new CircuitBreaker(id, location, name, initialState, deviceAPI);
            case CD_PLAYER -> new CDplayer(id, location, name, initialState);
            case WASHING_MACHINE -> new WashingMachine(id, location, name, initialState);
            default -> throw new IllegalArgumentException("Unknown device type: " + type);
        };
    }

    /**
     * Creates sensor based on SensorType.
     * Assigns auto-incremented ID and initial ON state.
     * @param sensorType Type of sensor
     * @param location Room where sensor is located
     * @param name Sensor name
     * @return AbstractSensor instance
     */
    public static AbstractSensor createSensor(SensorType sensorType, Room location, String name) {
        int id = devicerIdCounter++;
        DeviceState initialState = DeviceState.ON; // Sensors start ON

        return switch (sensorType){
            case HUMIDITY -> new HumiditySensor(id, location, name, initialState);
            case CO2 -> new СO2Sensor(id, location, name, initialState);
            case WIND -> new WindSensor(id, location, name, initialState);
            case TEMPERATURE -> new TemperatureSensor(id, location, name, initialState);
        };
    }
}
```

**Příklad použití:**

```java
//Device
        Device fridge = DeviceFactory.createDevice(DeviceType.FRIDGE, kitchen, "Fridge", deviceAPI);
        kitchen.addDevice(fridge);
        deviceAPI.registerDevice(fridge);
//Sensor
        Device windSensor = DeviceFactory.createSensor(SensorType.WIND, garden, "Wind sensor");
        garden.addDevice(windSensor);
        deviceAPI.registerDevice(windSensor);
```

**Důvod:**

Pattern byl zvolen v projektu z několika důvodů:
​

 - **Centralizace logiky vytváření:** Všechna zařízení se vytvářejí na jednom místě, což usnadňuje správu a údržbu

 - **Automatická správa ID:** Factory automaticky přiděluje unikátní ID pomocí devicerIdCounter, což eliminuje možnost duplicitních ID

 - **Konzistentní inicializace:** Všechna zařízení začínají ve stavu OFF, sensory ve stavu ON, což zajišťuje konzistentní chování systému

 - **Rozšiřitelnost:** Přidání nového typu zařízení vyžaduje pouze úpravu switch příkazu ve factory, nikoliv změny v mnoha částech kódu

---

## State Pattern + Template Method + Flyweight
> Poznámka: Implementace **State Pattern** v tomto projektu 
současně využívá <br> **Template Method Pattern** pro 
unifikované přechody mezi stavy a **Flyweight Pattern** pro úsporu paměti.

**Účel**:

- **State Pattern** řeší problém objektu, který se chová různě v závislosti na svém vnitřním stavu. Místo používání mnoha if-else nebo switch podmínek rozesetých po celém kódu, pattern zapouzdřuje chování specifické pro každý stav do samostatných tříd.
​

- **Template Method Pattern** v rámci State definuje společnou "šablonu" pro přechody mezi stavy, kterou všechny konkrétní stavy používají. Zajišťuje konzistentní způsob změny stavu napříč celým systémem.
​

- **Flyweight Pattern** zajišťuje, že state objekty jsou vytvořeny pouze jednou při inicializaci zařízení a následně jsou znovu používány. To šetří paměť, protože state objekty neobsahují měnící se data (pouze logiku).

**Implementace v kódu**:

Context třída `Device`, jen ukázka:

```java
public class Device implements EventSource, EventHandler {
    // State Pattern - jednotlivé stavy
    private final DeviceStateHandler offState;
    private final DeviceStateHandler onState;
    private final DeviceStateHandler workingState;
    private final DeviceStateHandler brokenState;
    private final DeviceStateHandler repairingState;
    private DeviceStateHandler currentStateHandler;
    private DeviceState deviceStateEnum;

    protected Device(int id, Room location, String name, 
                    DeviceState deviceStateEnum, DeviceType type) {
        // Inicializace všech state handlerů
        this.offState = new OffDeviceState(this);
        this.onState = new OnDeviceState(this);
        this.workingState = new WorkingDeviceState(this);
        this.brokenState = new BrokenDeviceState(this);
        this.repairingState = new RepairingDeviceState(this);
        this.currentStateHandler = offState;
    }

    // Delegování na aktuální stav
    void performTurnOn() {
        currentStateHandler.onTurnOn();
    }

    void performTurnOff() {
        currentStateHandler.onTurnOff();
    }

    void performUse(HouseholdMember member) {
        currentStateHandler.onUse(member);
    }
}

```

```java
//DeviceStateHandler interface
public interface DeviceStateHandler {
    // Kontroly možností
    boolean canBeUsed();
    boolean canBeTurnedOn();
    boolean canBeTurnedOff();
    boolean canBeRepaired();

    // Akce vyvolávající přechody mezi stavy
    void onUse(HouseholdMember member);
    void onStopUsing(HouseholdMember member);
    void onTurnOn();
    void onTurnOff();
    void onBreak();
    void onStartRepair();
    void onFinishRepair();
}
```

```java
/**
 * Abstract base class for device states using State Pattern.
 * Implements Flyweight Pattern for state reuse.
 * Provides default implementations that throw exceptions - subclasses override allowed operations.
 */
public abstract class AbstractDeviceState implements DeviceStateHandler {

    protected final Device device;

    /**
     * Creates state handler for device.
     * @param device Device to handle state for
     */
    protected AbstractDeviceState(Device device) {
        this.device = device;
    }

    /**
     * Changes device to target state using Flyweight pattern.
     * Reuses existing state handlers instead of creating new ones.
     * @param targetState State to transition to
     */
    protected void changeToState(DeviceState targetState) {
        device.setCurrentStateHandler(getStateHandler(targetState));
        device.setDeviceStateEnum(targetState);
    }

    /**
     * Gets reusable state handler for target state (Flyweight pattern).
     * @param targetState Target state
     * @return State handler instance
     */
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

    /**
     * Breaks device - allowed from any state.
     */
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
```

Příklad konkrétní implementace (`OffDeviceState`):
```java
/**
 * OFF state - device is powered off.
 * Can only be turned on.
 */
public class OffDeviceState extends AbstractDeviceState {

    public OffDeviceState(Device device) {
        super(device);
    }

    @Override
    public boolean canBeTurnedOn() {
        return true;
    }

    @Override
    public void onTurnOn() {
        changeToState(DeviceState.ON);
        device.setDeviceStateEnum(DeviceState.ON);
    }
}
```

**Důvod:**

**State Pattern** byl zvolen z těchto důvodů:
​

- **Eliminace složitých podmínek:** Bez State Pattern by kód obsahoval mnoho if-else pro kontrolu aktuálního stavu před každou operací (např. "můžu zapnout jen když jsem OFF")
​

- **Bezpečnost přechodů:** Každý stav definuje pouze operace, které jsou z něj povolené - pokus o neplatnou operaci vyhodí exception
​

- **Simulace reálného chování:** Smart home zařízení mají v realitě komplexní životní cyklus (zapnuto → používá se → poškozeno → opravuje se) který pattern přesně modeluje
​

**Template Method Pattern** byl přidán pro:
​

- **Konzistenci přechodů:** Všechny state třídy používají stejnou metodu changeToState(), což zajišťuje, že přechod mezi stavy probíhá vždy stejně (nastavení handleru i enumu)
​

- **Eliminaci duplicitního kódu:** Bez template method by každá state třída musela implementovat logiku přechodu samostatně, což by vedlo k opakování kódu
​

- **Snadnou údržbu:** Pokud se změní způsob přechodu mezi stavy, stačí upravit pouze metodu changeToState() v AbstractDeviceState
​

**Flyweight Pattern** byl implementován kvůli:
​

- **Úspoře paměti:** V simulaci může být desítky až stovky zařízení - bez Flyweight by každé zařízení vytvářelo 5 nových state objektů při každém přechodu
​

- **Výkonu:** State objekty jsou immutable (obsahují pouze logiku, ne data), takže jejich znovupoužití je bezpečné a rychlé
​

- **Jednoduchosti:**  Každý Device má svých vlastních 5 state handlerů. State objekty se vytvoří jednou v konstruktoru Device a pak se jen mění reference `currentStateHandler`, místo vytváření nových instancí.


## Template Method Pattern

**Účel**: <br>
Template Method Pattern definuje kostru algoritmu v abstraktní 
třídě a nechává podtřídy implementovat 
specifické kroky.

**Implementace v kódu**:

Abstraktní třída (`AbstractSensor`), definuje šablonu:

```java
/**
 * Abstract base class for all sensors.
 * Uses Template Method Pattern for measurement logic.
 * Subclasses implement performMeasurement() to provide specific sensor logic.
 */
public abstract class AbstractSensor extends Device {

    private final SensorType sensorType;

    /**
     * Current measured value.
     */
    protected double currentValue;

    /**
     * Threshold values for generating events.
     */
    protected double minThreshold;
    protected double maxThreshold;

    /**
     * Creates sensor with specified type.
     * All sensors consume minimal electricity (0.001 per tick).
     * @param id Sensor ID
     * @param location Room where sensor is installed
     * @param name Sensor name
     * @param deviceStateEnum Initial state
     * @param sensorType Type of sensor
     */
    public AbstractSensor(int id, Room location, String name,
                          DeviceState deviceStateEnum, SensorType sensorType) {
        super(id, location, name, deviceStateEnum, DeviceType.SENSOR);
        this.sensorType = sensorType;
        this.currentValue = 0.0;
        consumptionPerTick.put(ConsumptionType.ELECTRICITY, 0.001);
    }

    /**
     * Template Method: performs measurement if sensor is ON.
     * Calls abstract performMeasurement() implemented by subclasses.
     */
    public final void measure(){
        if (getDeviceStateEnum() != DeviceState.ON){
            return;
        }

        currentValue = performMeasurement();
    }

    /**
     * Abstract method for specific sensor measurement logic.
     * Implemented by subclasses (HumiditySensor, TemperatureSensor, etc.).
     * @return Measured value
     */
    protected abstract double performMeasurement();

    /**
     * Checks measured value and generates events if critical.
     */
    protected void checkThresholds(){
        if (currentValue < minThreshold || currentValue > maxThreshold) {
            EventType type = switch (sensorType) {
                case TEMPERATURE -> EventType.TEMPERATURE_ALERT;
                case HUMIDITY -> EventType.WATER_LEAK;
                case WIND -> EventType.WIND_ALERT;
                case CO2 -> EventType.CO2_ALERT;
            };

            EventManager.getInstance().generateEvent(this, this, type);
        }
    }
    @Override
    public void eventOccuired() {
        measure();
        checkThresholds();
    }
```

Příklad konkrétní implementace (`HumiditySensor`):

```java
/**
 * Humidity sensor - measures relative humidity (%).
 * Critical values: < 30% (too dry), > 80% (mold risk/leak).
 */
public class HumiditySensor extends AbstractSensor {

    private static final Random random = new Random();

    public HumiditySensor(int id, Room location, String name, DeviceState deviceStateEnum) {
        super(id, location, name, deviceStateEnum, SensorType.HUMIDITY);

        setMinThreshold(30.0);
        setMaxThreshold(80.0);
    }

    /**
     * Generates realistic humidity value using Gaussian (normal) distribution.
     * Mean: 45% (typical indoor humidity)
     * Standard deviation: 10%
     * ~68% of values fall within 35-55%
     * Extreme values trigger events only occasionally
     */
    @Override
    protected double performMeasurement() {
        double baseHumidity = 45.0 + random.nextGaussian() * 10.0;

        // Clamp to valid range [0-100%]:
        // - If < 0 → set to 0
        // - If > 100 → set to 100
        // - Otherwise → keep original value
        return Math.max(0.0, Math.min(100.0, baseHumidity));
    }
}

```

**Důvod:**

Pattern byl zvolen v projektu z těchto důvodů:
​

- **Odstranění duplicitního kódu:** Všechny sensory sdílejí společnou logiku (kontrola stavu, kontrola thresholdů, generování eventů), ale liší se ve způsobu měření
​​

 - **Snadné přidání nového sensoru:** Stačí vytvořit novou třídu, dědit z AbstractSensor a implementovat jen performMeasurement() - zbytek je zdědený
​

- **Rozdělení zodpovědnosti:** Abstraktní třída řeší "kdy a jak" měřit, konkrétní třídy řeší "co" měřit
​

- **Realistická simulace:** Každý typ sensoru má vlastní rozdělení hodnot odpovídající reálným fyzikálním podmínkám



## Dependency Injection Pattern


**Účel**: <br>
Dependency Injection odděluje objekt od vytváření jeho závislostí, takže místo aby si třída sama vytvářela, co potřebuje, dostane to zvenku jako parametr. 

**Implementace v kódu**:

```java
/**
 * Represents a person living in the house.
 * Can use devices and sports equipment based on role permissions.
 * Implements EventHandler for reacting to events and EventSource for generating events.
 */
public class HouseholdMember implements EventHandler, EventSource {

    private final String name;
    private final Role role;
    private Room currentRoom;
    private ActivityState state;
    private final DeviceAPI deviceAPI;
    private final Map<Device, Integer> deviceUsageCount;
    private final Map<SportsEquipment, Integer> sportsEquipmentUsageCount;

    /**
     * Creates a new household member.
     * Uses Dependency Injection for DeviceAPI.
     * @param name Person's name
     * @param role Person's role (defines permissions)
     * @param initialRoom Starting room
     * @param deviceAPI API for device interactions
     */
    public HouseholdMember(String name, Role role, Room initialRoom, DeviceAPI deviceAPI){
        this.name = name;
        this.role = role;
        this.currentRoom = initialRoom;
        this.state = ActivityState.IDLE;
        this.deviceUsageCount = new HashMap<>();
        this.sportsEquipmentUsageCount = new HashMap<>();
        this.deviceAPI = deviceAPI;
        initialRoom.addHouseholdMember(this);
    }

    /**
     * Uses device if person is available and has permission.
     * Records usage for statistics.
     * @param device Device to use
     * @return true if successfully started using device
     */
    public boolean useDevice(Device device) {
        if (!isAvailable()){
            return false;
        }

        if (!canPerform(device, Permission.USE)){
            return false;
        }

        boolean success = deviceAPI.use(device, this);
        if (success){
            moveTo(device.getLocation());
            this.state = ActivityState.USING_DEVICE;
            recordDeviceUsage(device);
            stopUsingDevice(device);
        }

        return success;
    }
    
    //...
```

**Důvod:**
 - HouseholdMember neobsahuje žádný kód typu new DeviceAPIImpl(), takže není pevně svázaný s konkrétní implementací API.
​
## Facade


**Účel**: <br>
Facade Pattern poskytuje jednoduché, sjednocené rozhraní k složitému subsystému. Místo aby klient musel znát všechny detaily a volat mnoho metod různých tříd, Facade nabízí vyšší úroveň abstrakce s jednoduchými metodami, které skrývají komplexitu za sebou.

**Implementace v kódu**:
```java
/**
 * Facade for device operations.
 * Provides simplified interface for device interactions with validation.
 * Manages device registry and batch operations.
 */
public class DeviceAPI {

    private final List<Device> devices;

    /**
     * Creates new DeviceAPI instance.
     */
    public DeviceAPI() {
        this.devices = new ArrayList<>();
    }

    /**
     * Registers device in the system.
     * @param device Device to register
     */
    public void registerDevice(Device device) {
        devices.add(device);
    }

    /**
     * Gets all registered devices.
     * @return Unmodifiable list of devices
     */
    public List<Device> getDevices() {
        return Collections.unmodifiableList(devices);
    }


    /**
     * Starts using device with validation.
     * Validates that device and member are not null and device can be used.
     * @param device Device to use
     * @param member Person using the device
     * @return true if successfully started using
     */
    public boolean use(Device device, HouseholdMember member) {
        if (device == null || member == null) return false;
        if (!device.canBeUsed()) return false;
        device.performUse(member);
        return true;
    }

    /**
     * Stops using device.
     * @param device Device to stop using
     * @param member Person stopping usage
     */
    public void stopUsing(Device device, HouseholdMember member) {
        if (device == null || member == null) return;
        device.performStopUsing(member);
    }

    /**
     * Turns on device with validation.
     * @param device Device to turn on
     * @return true if successfully turned on
     */
    public boolean turnOn(Device device){
        if (device == null) return false;
        if (!device.canBeTurnedOn()) return false;
        device.performTurnOn();
        return true;
    }

    /**
     * Turns off device with validation.
     * @param device Device to turn off
     * @return true if successfully turned off
     */
    public boolean turnOff(Device device){
        if (device == null) return false;
        if (!device.canBeTurnedOff()) return false;
        device.performTurnOff();
        return true;
    }

    /**
     * Repairs broken device.
     * Validates that device is broken and can be repaired.
     * @param device Device to repair
     * @param member Person performing repair
     * @return true if successfully repaired
     */
    public boolean repair(Device device, HouseholdMember member){
        if (device == null || member == null) return false;
        if (!device.canBeRepaired()) return false;
        device.performStartRepair();
        return true;
    }
public boolean finishRepair(Device device){
        if (device == null) return false;
        if (device.getDeviceStateEnum() != DeviceState.REPAIRING) return false;
        device.performFinishRepair();
        return true;
    }


    public void finishAllRepairs(){
        for (Device device : devices) {
            if (device.getDeviceStateEnum() == DeviceState.REPAIRING){
                finishRepair(device);
            }
        }
    }

    public void updateConsumptionForAllDevices() {
        for (Device device : devices) {
            device.updateConsumption();
        }
    }
    public List<Device> getUsableDevices(){
        List<Device> usableDevices = new ArrayList<>();
        for (Device device : devices) {
            DeviceType type = device.getType();
            if(type == DeviceType.WASHING_MACHINE || type == DeviceType.STOVE || type == DeviceType.FRIDGE || type == DeviceType.CD_PLAYER){
                usableDevices.add(device);
            }
        }
        return usableDevices;
    }
```

**Důvod:**

- **Zjednodušení pro klienta:** HouseholdMember nemusí znát všechny metody Device (např. canBeUsed(), canBeTurnedOn(), performUse()), stačí mu volat deviceAPI.use()
# Spuštění aplikace
---