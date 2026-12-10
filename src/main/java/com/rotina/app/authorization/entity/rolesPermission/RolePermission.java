package com.rotina.app.authorization.entity.rolesPermission;

import com.rotina.app.authorization.entity.Permission;
import com.rotina.app.authorization.entity.Role;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class RolePermission {

    @EmbeddedId
    private RolesPermissionKey id = new RolesPermissionKey();

    @ManyToOne
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;

    @ManyToOne
    @MapsId("permissionId")
    @JoinColumn(name = "permission_id")
    private Permission permission;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @Column(name = "deleted_at")
    private Instant deletedAt = Instant.now();

    @Transient
    private Instant now = Instant.now();

    public Permission getPermission() {
        return permission;
    }

    public void setPermission(Permission permission) {
        this.permission = permission;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt() {
        this.createdAt = now;
        this.updatedAt = now;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt() {
        this.updatedAt = now;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt() {
        this.deletedAt = now;
    }

    public RolesPermissionKey getId() {
        return id;
    }

}
