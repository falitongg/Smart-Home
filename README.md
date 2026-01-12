# SmartHome-omo

//TODO : 
noise sensor - > co2 sensor,
твои паттерны

<details><summary>пример структуры описания паттерна:</summary>

**Účel**:

**Implementace v kódu**:

**Použité třídy**

**Důvod:**
</details>


# Obsah
 - [Použité design patterny](#použité-design-patterny)
 - [Funkční požadavky](url)
 - [Design patterny](url)
 - [Spuštění aplikace](url)
---
# Použité design patterny
 - Factory Method
 - State
 - Dependency Injection
 - Flyweight
 - Facade
 - Template Method
 - Defensive Copy pattern
 
---
## Funkční požadavky
---
# Design patterny



## 1. Factory Method Pattern
**Účel**: <br>
Factory Method Pattern řeší problém vytváření objektů tím, že skrývá konstruktory konkrétních tříd a poskytuje jednotné rozhraní pro jejich vytváření. Pattern centralizuje logiku vytváření objektů na jedno místo.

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

 - **Type safety:** Použití enum typů (DeviceType, SensorType) zajišťuje type-safe vytváření objektů


---
## Spuštění aplikace
---