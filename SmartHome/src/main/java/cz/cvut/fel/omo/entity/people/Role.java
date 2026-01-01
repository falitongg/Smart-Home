package cz.cvut.fel.omo.entity.people;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.people.util.Permission;
import cz.cvut.fel.omo.entity.people.util.RoleName;

import java.util.*;

public class Role {
    private final Map<Device, Set<Permission>> allowedActions;
    private final RoleName roleName;

    public Role(RoleName roleName) {
        this.roleName = roleName;
        this.allowedActions = new HashMap<>();
    }

    public void addPermission(Device device, Permission permission) {
        allowedActions
                .computeIfAbsent(device, k -> new HashSet<>())
                .add(permission);
    }

    public Set<Permission> getAllowedPermissions(Device device) {
        Set<Permission> permissions = allowedActions.get(device);
        return permissions != null ?
                Collections.unmodifiableSet(permissions) : Collections.emptySet();
    }

    public void removePermission(Device device, Permission permission) {
        Set<Permission> permissions = allowedActions.get(device);
        if (permissions != null) {
            permissions.remove(permission);
            if (permissions.isEmpty()) {
                allowedActions.remove(device);
            }
        }

    }
}
