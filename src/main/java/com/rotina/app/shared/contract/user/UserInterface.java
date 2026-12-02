package com.rotina.app.shared.contract.user;

import com.rotina.app.user.entity.Users;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserInterface extends CrudRepository<Users, UUID> {
    @Override
    Users save(Users entity);

    Optional<Users> findByUsername(String username);

    @Override
    Optional<Users> findById(UUID id);
}
