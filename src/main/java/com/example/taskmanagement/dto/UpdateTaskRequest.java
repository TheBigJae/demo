package com.example.taskmanagement.dto;

import com.example.taskmanagement.model.TaskStatus;

import java.time.LocalDateTime;

public record UpdateTaskRequest(
        String title,
        String description,
        TaskStatus status,
        LocalDateTime dueDate
) {}
