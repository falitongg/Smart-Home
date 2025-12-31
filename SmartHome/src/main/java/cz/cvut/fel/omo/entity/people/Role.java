package cz.cvut.fel.omo.entity.people;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.people.util.Permission;

import java.util.Map;
import java.util.Set;

public class Role {
    private Map<Device, Set<Permission>> allowedActions;
    private String roleName;

    //TODO
    public void addPermission(Device device, Permission permission) {

    }

    //TODO
    public Set<Permission> getAllowedPermissions(Device device) {
        return null;
    }

    //TODO
    public void removePermission(Device device, Permission permission) {

    }
}
