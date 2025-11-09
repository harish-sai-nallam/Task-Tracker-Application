package com.TaskTracker.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="tasks")
public class Task {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    @Column(name="TaskId",nullable = false,updatable = false)
    private UUID taskId;

    @Column(name="description")
    private String description;

    @Column(name="due_date",nullable = false)
    private LocalDateTime dueDate;

    @Column(name="title",nullable = false)
    private String title;

    @Column(name="priority",nullable = false)
    private TaskPriority priority;

    @Column(name="status",nullable = false)
    private TaskStatus status;

    @ManyToOne(fetch =FetchType.LAZY)
    @JoinColumn(name="taskListId")
    private TaskList taskList;

    @Column(name="created_on")
    private LocalDateTime createdOn;

    @Column(name="updated_on")
    private LocalDateTime updatedOn;

    public Task(){}

    public Task(UUID taskId, String title, String description,
                LocalDateTime dueDate,TaskList taskList, TaskPriority priority,
                TaskStatus status, LocalDateTime createdOn, LocalDateTime updatedOn) {
        this.taskId = taskId;
        this.description = description;
        this.dueDate = dueDate;
        this.taskList=taskList;
        this.title = title;
        this.priority = priority;
        this.status = status;
        this.createdOn = createdOn;
        this.updatedOn = updatedOn;
    }

    public UUID getTaskId() {
        return taskId;
    }

    public void setTaskId(UUID taskId) {
        this.taskId = taskId;
    }

    public TaskList getTaskList() {
        return taskList;
    }

    public void setTaskList(TaskList taskList) {
        this.taskList = taskList;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public LocalDateTime getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(LocalDateTime updatedOn) {
        this.updatedOn = updatedOn;
    }
}


