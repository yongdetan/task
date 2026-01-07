package com.yongde.task.service;

import com.yongde.task.domain.CreateTaskRequest;
import com.yongde.task.domain.entity.Task;

public interface TaskService {

    Task CreateTask(CreateTaskRequest request);
}
