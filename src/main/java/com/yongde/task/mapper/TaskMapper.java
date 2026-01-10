package com.yongde.task.mapper;

import com.yongde.task.domain.CreateTaskRequest;
import com.yongde.task.domain.UpdateTaskRequest;
import com.yongde.task.domain.dto.CreateTaskRequestDto;
import com.yongde.task.domain.dto.TaskDto;
import com.yongde.task.domain.dto.UpdateTaskRequestDto;
import com.yongde.task.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);

    UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);

    TaskDto toDto(Task task);

}
