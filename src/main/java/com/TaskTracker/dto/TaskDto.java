package com.TaskTracker.dto;

import com.TaskTracker.entity.TaskPriority;
import com.TaskTracker.entity.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(
        UUID taskId,
        String title,
        LocalDateTime dueDate,
        String description,
        TaskPriority priority,
        TaskStatus status
        ) {
}
