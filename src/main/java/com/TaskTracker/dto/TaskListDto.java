package com.TaskTracker.dto;

import java.util.List;
import java.util.UUID;

public record TaskListDto(
        UUID taskListId,
        String title,
        String description,
        List<TaskDto> tasks,
        int count,
        Double progress
) {
}
