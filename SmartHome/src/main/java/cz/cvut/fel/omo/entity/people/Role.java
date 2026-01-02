package cz.cvut.fel.omo.entity.people;

import cz.cvut.fel.omo.entity.devices.Device;
import cz.cvut.fel.omo.entity.devices.util.DeviceType;
import cz.cvut.fel.omo.entity.people.util.Permission;
import cz.cvut.fel.omo.entity.people.util.RoleName;

import java.util.*;

public class Role {
    private final Map<DeviceType, Set<Permission>> allowedActions;
    private final RoleName roleName;

    public Role(RoleName roleName) {
        this.roleName = roleName;
        this.allowedActions = new HashMap<>();
    }

    public void addPermission(DeviceType deviceType, Permission permission) {
        allowedActions.computeIfAbsent(deviceType, t -> new HashSet<>()).add(permission);
    }

    public Set<Permission> getAllowedPermissions(DeviceType deviceType) {
        Set<Permission> permissions = allowedActions.get(deviceType);
        return permissions != null ?
                Collections.unmodifiableSet(permissions) : Collections.emptySet();
    }

    public void removePermission(DeviceType deviceType, Permission permission) {
        Set<Permission> permissions = allowedActions.get(deviceType);
        if (permissions != null) {
            permissions.remove(permission);
            if (permissions.isEmpty()) {
                allowedActions.remove(deviceType);
            }
        }
    }

    public Map<DeviceType, Set<Permission>> getAllowedActions() {
        return Collections.unmodifiableMap(allowedActions);
    }

    public RoleName getRoleName() {
        return roleName;
    }
}
