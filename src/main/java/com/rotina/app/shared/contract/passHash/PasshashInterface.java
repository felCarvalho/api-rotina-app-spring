package com.rotina.app.shared.contract.passHash;

import com.rotina.app.auth.entity.PassHash;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface PasshashInterface  extends CrudRepository<PassHash, UUID> {
   Optional<PassHash> findByUserId(UUID userId);

    @Override
    PassHash save(PassHash entity);
}
