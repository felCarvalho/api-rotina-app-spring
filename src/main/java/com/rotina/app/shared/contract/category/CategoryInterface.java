package com.rotina.app.shared.contract.category;

import com.rotina.app.category.entity.Category;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface CategoryInterface extends CrudRepository<Category, UUID> {
    Iterable<Category> findByUserId(UUID id);

    @Override
    Optional<Category> findById(UUID id);

    Optional<Category> findByCategoryTitle(String Title);

    @Override
    <S extends Category> S save(S entity);
}
