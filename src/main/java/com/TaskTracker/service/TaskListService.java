package com.TaskTracker.service;

import com.TaskTracker.entity.TaskList;

import java.util.List;
import java.util.UUID;

public interface TaskListService {
    List<TaskList> listTaskList();
    TaskList createTaskList(TaskList taskList);
    TaskList getById(UUID taskListId);
    TaskList update(UUID taskListId,TaskList taskList);
    void delete(UUID taskListId);
}
