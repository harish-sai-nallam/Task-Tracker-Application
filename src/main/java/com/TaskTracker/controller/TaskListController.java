package com.TaskTracker.controller;

import com.TaskTracker.dto.TaskListDto;
import com.TaskTracker.entity.TaskList;
import com.TaskTracker.mapper.TaskListMapper;
import com.TaskTracker.service.TaskListService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/task-lists")
public class TaskListController {
    private final TaskListService service;
    private final TaskListMapper mapper;

    public TaskListController(TaskListService service,TaskListMapper mapper){
        this.service=service;
        this.mapper=mapper;
    }


    @PostMapping
    public ResponseEntity<TaskListDto> create(@RequestBody TaskListDto taskListDto){
        TaskList returned=service.createTaskList(mapper.fromDto(taskListDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(returned));
    }


    @GetMapping(path = "/{task_List_Id}")
    public ResponseEntity<TaskListDto> getById(@PathVariable("task_List_Id") UUID taskListId){
        TaskList fetchedTaskList=service.getById(taskListId);
        return ResponseEntity.ok(mapper.toDto(fetchedTaskList));
    }

    @GetMapping
    public ResponseEntity<List<TaskListDto>> getAllTaskList(){
        return ResponseEntity.ok(service.listTaskList()
                .stream().map(mapper::toDto).toList());

    }


    @PutMapping(path="/{task_List_Id}")
    public ResponseEntity<TaskListDto> update
            (@PathVariable("task_List_Id") UUID taskListId, @RequestBody TaskListDto taskListDto)
    {
        TaskList taskList=mapper.fromDto(taskListDto);
        return ResponseEntity.ok(mapper.toDto(service.update(taskListId,taskList)));
    }


    @DeleteMapping(path = "/{task_List_Id}")
    public ResponseEntity delete(@PathVariable("task_List_Id") UUID taskListId){
        service.delete(taskListId);
        return ResponseEntity.noContent().build();
    }

}
