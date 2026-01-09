package cz.cvut.fel.omo.entity.devices.factory;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.DeviceAPI;
import cz.cvut.fel.omo.entity.devices.util.DeviceStateHandler;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Floor;
import cz.cvut.fel.omo.entity.house.House;
import cz.cvut.fel.omo.entity.house.Room;
import cz.cvut.fel.omo.event.Event;
import cz.cvut.fel.omo.event.EventType;

/**
 * Circuit breaker device.
 * Does not consume resources.
 */
public class CircuitBreaker extends Device {

    private final DeviceAPI deviceAPI;

    public CircuitBreaker(int id, Room location, String name, DeviceState state, DeviceAPI deviceAPI) {
        super(id, location, name, state, DeviceType.CIRCUIT_BREAKER);
        this.deviceAPI = deviceAPI;
        // Consumes nothing
    }

    @Override
    public void handle(Event event) {
        if (event.getEventType() != EventType.ELECTRICITY_OUTAGE) {
            return;
        }

        House house = getLocation()
                .getFloor()
                .getHouse();

        for (Floor floor : house.getFloors()) {
            for (Room room : floor.getRooms()) {
                for (Device device : room.getDevices()) {

                    if (device == this) continue;

                    switch (device.getType()) {
                        case SENSOR:
                        case FRIDGE:
                        case CIRCUIT_BREAKER:
                            // nutná zařízení → nevypínáme
                            break;

                        default:
                            deviceAPI.turnOff(device);
                    }
                }
            }

            event.setHandled(true);
        }
    }
}
