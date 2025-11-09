package com.TaskTracker.mapper;

import com.TaskTracker.dto.TaskListDto;
import com.TaskTracker.entity.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList taskList);
}
