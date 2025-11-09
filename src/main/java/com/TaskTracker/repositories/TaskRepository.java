package com.TaskTracker.repositories;

import com.TaskTracker.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByTaskListTaskListId(UUID taskListId);
    Optional<Task> findByTaskListTaskListIdAndTaskId(UUID taskListId, UUID taskId);
    void deleteByTaskListIdAndTaskId(UUID taskListId,UUID taskId);
}

