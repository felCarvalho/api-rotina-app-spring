package com.rotina.app.shared.contract.role;

import com.rotina.app.authorization.entity.Role;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RoleInterface extends CrudRepository<Role, String> {
    @Override
    <S extends Role> Iterable<S> saveAll(Iterable<S> entities);

    Optional<Role> findBySlug(String slug);
}
