package com.yongde.task.domain;

import com.yongde.task.domain.entity.TaskPriority;
import com.yongde.task.domain.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority
) {
}
