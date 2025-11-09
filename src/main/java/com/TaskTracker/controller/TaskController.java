package com.TaskTracker.controller;

import com.TaskTracker.dto.TaskDto;
import com.TaskTracker.entity.Task;
import com.TaskTracker.mapper.TaskMapper;
import com.TaskTracker.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "task-list/{task_List_Id}/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService,TaskMapper taskMapper){
        this.taskService=taskService;
        this.taskMapper=taskMapper;
    }

    @PostMapping
    public ResponseEntity<TaskDto> create(@PathVariable("task_List_Id") UUID taskListid,
                                          @RequestBody TaskDto taskDto)
    {
        Task task=taskService.addTask(taskListid,taskMapper.fromDto(taskDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(taskMapper.toDto(task));
    }

    @GetMapping(path="/{task_Id}")
    public ResponseEntity<Optional<TaskDto>> getTask(@PathVariable("task_List_Id") UUID taskListId
            , @PathVariable("task_Id") UUID taskId){
        return ResponseEntity.ok(taskService.get(taskListId,taskId).map(taskMapper::toDto));
    }


    @PutMapping(path = "/{task_Id}")
    public ResponseEntity<TaskDto> updateTask
            (@PathVariable("task_List_Id") UUID taskListId,@PathVariable("task_Id") UUID taskId,
            @RequestBody TaskDto taskDto)
    {
        Task returnedTask=taskService.update(taskListId,taskId,taskMapper.fromDto(taskDto));
        return ResponseEntity.ok(taskMapper.toDto(returnedTask));
    }

    @DeleteMapping(path = "/{task_Id")
    public ResponseEntity deleteTask(@PathVariable("task_List_Id") UUID taskListId, @PathVariable("task_Id") UUID taskId){
        taskService.delete(taskListId,taskId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping
    public ResponseEntity<List<TaskDto>> getAll(@PathVariable("task_List_Id") UUID taskListId){
        List<Task> tasks=taskService.listOfTasks(taskListId);
        return ResponseEntity.ok(tasks.stream().map(taskMapper::toDto).toList());
    }
}
