package cz.cvut.fel.omo.entity.devices;

import cz.cvut.fel.omo.entity.devices.util.enums.DeviceState;
import cz.cvut.fel.omo.entity.devices.util.enums.DeviceType;
import cz.cvut.fel.omo.entity.house.Room;

public class DeviceWithContent extends Device {
    private boolean hasContent;

    public DeviceWithContent(int id, Room location, boolean mayContainContent, String name, DeviceState state, DeviceType type, boolean hasContent) {
        super(id, location, mayContainContent, name, state, type);
        this.hasContent = hasContent;
    }

    public void getContent() {

    }

    public void setContent(){

    }
}
