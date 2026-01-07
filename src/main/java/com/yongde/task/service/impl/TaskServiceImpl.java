package com.yongde.task.service.impl;

import com.yongde.task.domain.CreateTaskRequest;
import com.yongde.task.domain.entity.Task;
import com.yongde.task.domain.entity.TaskStatus;
import com.yongde.task.repository.TaskRepository;
import com.yongde.task.service.TaskService;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    @Override
    public Task CreateTask(CreateTaskRequest request) {
        Instant now = Instant.now();

        Task task = new Task(
            null,
            request.title(),
            request.description(),
            request.dueDate(),
            TaskStatus.OPEN,
            request.priority(),
            now,
            now
        );

        // returns task
        return taskRepository.save(task);
    }
}
