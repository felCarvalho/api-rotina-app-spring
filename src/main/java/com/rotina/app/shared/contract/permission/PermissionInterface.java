package com.rotina.app.shared.contract.permission;

import com.rotina.app.authorization.entity.Permission;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface PermissionInterface extends CrudRepository<Permission, UUID> {

    @Override
    <S extends Permission> Iterable<S> saveAll(Iterable<S> entities);
}
