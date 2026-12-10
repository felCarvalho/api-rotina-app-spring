package com.rotina.app.authorization.entity;

import com.rotina.app.authorization.entity.rolesPermission.RolePermission;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.List;

@Entity
public class Role {

    private String name;

    @Id()
    @Column(unique = true, nullable = false)
    private String slug;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @OneToMany(mappedBy = "role")
    private List<RolePermission> rolesPermissions;

    public List<RolePermission> getRolesPermission() {
        return rolesPermissions;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    @Transient
    private Instant now = Instant.now();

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
}
