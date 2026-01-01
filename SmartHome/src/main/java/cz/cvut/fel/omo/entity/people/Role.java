package cz.cvut.fel.omo.entity.people;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.people.util.Permission;
import cz.cvut.fel.omo.entity.people.util.RoleName;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Role {
    private final Map<Device, Set<Permission>> allowedActions;
    private final RoleName roleName;

    public Role(RoleName roleName) {
        this.roleName = roleName;
        this.allowedActions = new HashMap<>();
    }

    //TODO
    public void addPermission(Device device, Permission permission) {
        allowedActions
                .computeIfAbsent(device, k -> new HashSet<>())
                .add(permission);
    }

    //TODO
    public Set<Permission> getAllowedPermissions(Device device) {
        return null;
    }

    //TODO
    public void removePermission(Device device, Permission permission) {

    }
}
