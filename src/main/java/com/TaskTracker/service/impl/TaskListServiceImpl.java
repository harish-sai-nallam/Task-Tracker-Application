package com.TaskTracker.service.impl;

import com.TaskTracker.entity.TaskList;
import com.TaskTracker.repositories.TaskListRepository;
import com.TaskTracker.service.TaskListService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TaskListServiceImpl implements TaskListService {
    private final TaskListRepository taskListRepository;

    public TaskListServiceImpl(TaskListRepository taskListRepository){
        this.taskListRepository=taskListRepository;
    }
    @Override
    public List<TaskList> listTaskList() {
        return taskListRepository.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if(taskList.getTaskListId()!=null) throw new IllegalArgumentException();
        if(taskList.getTitle()==null || taskList.getTitle().isBlank()) throw new IllegalArgumentException();
        taskList.setUpdatedOn(LocalDateTime.now());
        taskList.setCreatedOn(LocalDateTime.now());
        return taskListRepository.save(taskList);
    }

    @Override
    public TaskList getById(UUID taskListId) {
        return taskListRepository.findById(taskListId).orElseThrow(()-> new IllegalCallerException());
    }


    @Transactional
    @Override
    public TaskList update(UUID taskListId, TaskList taskList) {
        if(taskListId==null) throw new IllegalArgumentException();
        if(taskListId!=taskList.getTaskListId()) throw new IllegalArgumentException();
        if(taskList.getTitle()==null || taskList.getTitle().isBlank()) throw new IllegalArgumentException();
        TaskList savedTaskList=taskListRepository.findById(taskListId).orElseThrow (()->new IllegalArgumentException());
        savedTaskList.setUpdatedOn(LocalDateTime.now());
        savedTaskList.setTitle(taskList.getTitle());
        savedTaskList.setDescription(taskList.getDescription());
        return taskListRepository.save(savedTaskList);
    }

    @Override
    public void delete(UUID taskListId) {
       taskListRepository.deleteById(taskListId);
    }

}
