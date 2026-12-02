package com.rotina.app.shared.contract.task;

import com.rotina.app.task.entity.Task;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface TaskInterface extends CrudRepository<Task, UUID> {
    @Override
    Optional<Task> findById(UUID id);

    @Override
    <S extends Task> S save(S entity);

    Optional<Task> findByTitle(UUID id);

    Iterable<Task> findByUserId(UUID id);

    Iterable<Task> findByTaskCategoryId(UUID id);

}
