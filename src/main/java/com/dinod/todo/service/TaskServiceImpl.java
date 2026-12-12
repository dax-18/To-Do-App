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


}
