package com.dinod.todo.service;

import com.dinod.todo.dto.TaskResponseDTO;
import com.dinod.todo.dto.TaskRequestDTO;
import com.dinod.todo.entity.TaskStatus;

import java.util.List;

public interface TaskService {
    // Create a new task
    TaskResponseDTO createTask(TaskRequestDTO request);

    // Retrieve all tasks
    List<TaskResponseDTO> getAllTasks();

    // Retrieve a task by ID
    TaskResponseDTO getTaskById(Long id);

    // Update an existing task
    TaskResponseDTO updateTask(Long id, TaskRequestDTO request);

    //Delete a task
    void deleteTask(Long id);

    //Retrieve tasks by status
    List<TaskResponseDTO> getTasksByStatus(TaskStatus status);

}
