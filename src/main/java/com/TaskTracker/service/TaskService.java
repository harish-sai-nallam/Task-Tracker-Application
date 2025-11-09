package com.TaskTracker.service;


import com.TaskTracker.entity.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskService {
    List<Task> listOfTasks(UUID taskListId);
    Task addTask(UUID taskListId,Task task);
    Optional<Task> get(UUID taskListId,UUID taskId);
    Task update(UUID taskListId,UUID taskId,Task task);
    void delete(UUID taskListId,UUID taskId);
}
