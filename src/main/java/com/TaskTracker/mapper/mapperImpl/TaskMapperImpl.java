package com.TaskTracker.mapper.mapperImpl;

import com.TaskTracker.dto.TaskDto;
import com.TaskTracker.entity.Task;
import com.TaskTracker.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {
    @Override
    public TaskDto toDto(Task task) {
        return  new TaskDto(
                task.getTaskId(),
                task.getTitle(),
                task.getDueDate(),
                task.getDescription(),
                task.getPriority(),
                task.getStatus()
        );
    }

    @Override
    public Task fromDto(TaskDto taskDto) {
        return new Task(
          taskDto.taskId(),
                taskDto.title(),
                taskDto.description(),
                taskDto.dueDate(),
                null,
                taskDto.priority(),
                taskDto.status(),
                null,
                null
        );
    }
}
