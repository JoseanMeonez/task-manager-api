package com.example.taskmanager.service;

import com.example.taskmanager.dto.CreateTaskRequest;
import com.example.taskmanager.dto.TaskDto;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    TaskDto createTask(CreateTaskRequest request, String username);
    TaskDto getTaskById(UUID id, String username);
    List<TaskDto> getAllTasksForUser(String username);
    TaskDto updateTask(UUID id, CreateTaskRequest request, String username);
    void deleteTask(UUID id, String username);
}
