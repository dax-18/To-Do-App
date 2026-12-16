package com.dinod.todo.controller;

import com.dinod.todo.dto.TaskRequestDTO;
import com.dinod.todo.dto.TaskResponseDTO;
import com.dinod.todo.entity.TaskStatus;
import com.dinod.todo.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    //Used constructor-based dependency injection with a private
    //final field, so the service is initialized when the controller
    //is created and doesn't need to be accessed or modified through
    //getters and setters.

    //Create a new task
    @PostMapping
    public ResponseEntity<TaskResponseDTO> createtask(
            @Valid @RequestBody TaskRequestDTO request) {
        TaskResponseDTO response = taskService.createTask(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //Retrieve all tasks
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks() {

        List<TaskResponseDTO> tasks = taskService.getAllTasks();

        return ResponseEntity.ok(tasks);
    }

    // Retrieve a task by ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(
            @PathVariable Long id) {

        TaskResponseDTO task = taskService.getTaskById(id);

        return ResponseEntity.ok(task);
    }

    //Update an existing task
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO request) {

        TaskResponseDTO updatedTask = taskService.updateTask(id, request);

        return ResponseEntity.ok(updatedTask);
    }

    //Delete a task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id) {

        return ResponseEntity.noContent().build();
    }

    //Filter tasks by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskResponseDTO>> getTaskByStatus(
            @PathVariable TaskStatus status) {

        List<TaskResponseDTO> tasks = taskService.getTasksByStatus(status);

        return ResponseEntity.ok(tasks);
    }


}
