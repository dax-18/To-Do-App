package com.dinod.todo.service;

import com.dinod.todo.dto.TaskRequestDTO;
import com.dinod.todo.dto.TaskResponseDTO;
import com.dinod.todo.entity.Task;
import com.dinod.todo.entity.TaskStatus;
import com.dinod.todo.exception.ResourceNotFoundException;
import com.dinod.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Create a new task
    @Override
    public TaskResponseDTO createTask(TaskRequestDTO request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        task.setStatus(TaskStatus.PENDING);

        Task savedTask = taskRepository.save(task);

        return convertToResponseDTO(savedTask);

    }

    // Retrieve all tasks
    @Override
    public List<TaskResponseDTO> getAllTasks() {

        return taskRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Retrieve a task by ID
    @Override
    public TaskResponseDTO getTaskById(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with ID: " + id
                        ));

        return convertToResponseDTO(task);
    }

    // Update an existing task
    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO request) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with ID: " + id
                        ));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        Task updatedTask = taskRepository.save(task);

        return convertToResponseDTO(updatedTask);
    }

    // Delete a task
    @Override
    public void deleteTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with ID: " + id
                        ));

        taskRepository.delete(task);
    }

    // Retrieve tasks by status
    @Override
    public List<TaskResponseDTO> getTasksByStatus(TaskStatus status) {

        return taskRepository.findByStatus(status)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Convert Task entity into TaskResponseDTO
    private TaskResponseDTO convertToResponseDTO(Task task) {

        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getPriority(),
                task.getStatus(),
                task.getDueDate()
        );
    }


}
