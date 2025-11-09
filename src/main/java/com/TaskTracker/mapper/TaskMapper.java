package com.TaskTracker.mapper;

import com.TaskTracker.dto.TaskDto;
import com.TaskTracker.entity.Task;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);
    TaskDto toDto(Task task);
}
