package com.rotina.app.authorization.entity.rolesPermission;

import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class RolesPermissionKey implements Serializable {
    private String roleId;
    private String permissionId;
}
