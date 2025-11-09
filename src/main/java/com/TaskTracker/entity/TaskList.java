package com.TaskTracker.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Entity
@Table(name="tasklists")
public class TaskList {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="taskListId",nullable = false,updatable = false)
    private UUID taskListId;

    @Column(name="title",nullable = false)
    private String title;

    @Column(name="description")
    private String description;

    @Column(name="createdOn")
    private LocalDateTime createdOn;

    @Column(name="updatedOn")
    private LocalDateTime updatedOn;

    @OneToMany(
            mappedBy = "taskList",
            cascade = {CascadeType.PERSIST,CascadeType.REMOVE}
    )
    private List<Task> tasks;

    public TaskList(){}

    public TaskList(UUID taskListId, String title, String description,
                    LocalDateTime createdOn, LocalDateTime updatedOn, List<Task> tasks) {
        this.taskListId = taskListId;
        this.title = title;
        this.description = description;
        this.createdOn = createdOn;
        this.updatedOn = updatedOn;
        this.tasks = tasks;
    }

    public UUID getTaskListId() {
        return taskListId;
    }

    public void setTaskListId(UUID taskListId) {
        this.taskListId = taskListId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
}
