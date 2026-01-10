package com.yongde.task.domain.dto;

import com.yongde.task.domain.entity.TaskPriority;
import com.yongde.task.domain.entity.TaskStatus;

import java.time.LocalDate;
import java.util.UUID;

// Response Dto (what client receives)
public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}
