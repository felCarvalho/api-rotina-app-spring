package com.rotina.app.shared.contract.role;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface Role extends CrudRepository<Role, String> {
    @Override
    <S extends Role> Iterable<S> saveAll(Iterable<S> entities);

    @Override
    Optional<Role> findById(String id);
}
