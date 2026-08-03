package com.dashboard.personal.dto.task;

import com.dashboard.personal.entity.Task;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequest {

    @NotBlank
    private String title;

    private String description;

    private Task.TaskStatus status;

    private Task.Priority priority;

    private LocalDate dueDate;
}