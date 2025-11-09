package com.TaskTracker.mapper.mapperImpl;

import com.TaskTracker.dto.TaskListDto;
import com.TaskTracker.entity.Task;
import com.TaskTracker.entity.TaskList;
import com.TaskTracker.entity.TaskStatus;
import com.TaskTracker.mapper.TaskListMapper;
import com.TaskTracker.mapper.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaskListMapperImpl implements TaskListMapper {
    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper){
        this.taskMapper=taskMapper;
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getTaskListId(),
                taskList.getTitle(),
                taskList.getDescription(),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream().map(taskMapper::toDto).toList()
                        ).orElse(null),
                Optional.ofNullable(taskList.getTasks()).map(List::size).orElse(0),
                calculateProgress(taskList.getTasks())
        );
    }

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.taskListId(),
                taskListDto.title(),
                taskListDto.description(),
                null, null,
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream().
                                map(taskMapper::fromDto)
                                .toList()
                        ).orElse(null)
        );
    }
    private Double calculateProgress(List<Task> tasks){
        if(tasks==null) return null;
        long closedTasksCount= tasks.stream()
                .filter(task -> task.getStatus()== TaskStatus.CLOSED).count();
        return (double)closedTasksCount/tasks.size();

    }
}
