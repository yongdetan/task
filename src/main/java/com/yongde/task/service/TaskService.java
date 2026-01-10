package com.yongde.task.service;

import com.yongde.task.domain.CreateTaskRequest;
import com.yongde.task.domain.UpdateTaskRequest;
import com.yongde.task.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    Task createTask(CreateTaskRequest request);

    List<Task> listTasks();

    Task updateTask(UUID taskId, UpdateTaskRequest request);

    void deleteTask(UUID taskId);
}
