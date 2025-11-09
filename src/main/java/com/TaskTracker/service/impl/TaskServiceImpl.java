package com.TaskTracker.service.impl;


import com.TaskTracker.entity.Task;
import com.TaskTracker.entity.TaskList;
import com.TaskTracker.entity.TaskPriority;
import com.TaskTracker.entity.TaskStatus;
import com.TaskTracker.repositories.TaskListRepository;
import com.TaskTracker.repositories.TaskRepository;
import com.TaskTracker.service.TaskService;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(TaskRepository taskRepository,TaskListRepository taskListRepository){
        this.taskRepository=taskRepository;
        this.taskListRepository=taskListRepository;
    }
    @Override
    public List<Task> listOfTasks(UUID taskListId) {
        return taskRepository.findByTaskListTaskListId(taskListId);
    }

    @Override
    public Task addTask(UUID taskListId,Task task) {
        if(task.getTaskId()!=null){
            throw  new IllegalArgumentException();
        }
        if(task.getTitle()==null || task.getTitle().isBlank()){
            throw new IllegalArgumentException();
        }
        if(task.getPriority()==null){
            task.setPriority(TaskPriority.MEDIUM);
        }
        task.setCreatedOn(LocalDateTime.now());
        task.setUpdatedOn(LocalDateTime.now());
        if(task.getStatus()==null){
            task.setStatus(TaskStatus.OPEN);
        }
        TaskList taskList=taskListRepository.findById(taskListId)
                .orElseThrow(()->new IllegalArgumentException("TaskList cannot be found or does not exists!"));
        task.setTaskList(taskList);
        return taskRepository.save(task);
    }

    @Override
    public Optional<Task> get(UUID taskListId,UUID taskId) {
        return taskRepository.findByTaskListTaskListIdAndTaskId(taskListId,taskId);
    }

    @Transactional
    @Override
    public Task update(UUID taskListId,UUID taskId, Task task) {
        if(taskId!=task.getTaskId()){
            throw new IllegalArgumentException("Task id's do not match!");
        }
        if(taskId==null){
            throw  new IllegalArgumentException("Task Id cannot be null!");
        }
        if(task.getStatus()==null){
            throw  new IllegalArgumentException("Task must have a valid status");
        }
        if(task.getPriority()==null){
            throw  new IllegalArgumentException("Task must have a valid priority");
        }
        Task existingTask=taskRepository.findByTaskListTaskListIdAndTaskId(taskListId,taskId)
                .orElseThrow(()-> new IllegalArgumentException("Cannot find the task"));

        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(task.getStatus());
        existingTask.setUpdatedOn(LocalDateTime.now());
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription((task.getDescription()));
        existingTask.setDueDate(task.getDueDate());

       return taskRepository.save(existingTask);
    }

    @Transactional
    @Override
    public void delete(UUID taskListId,UUID taskId) {
        taskRepository.deleteByTaskListIdAndTaskId(taskListId,taskId);
    }
}
