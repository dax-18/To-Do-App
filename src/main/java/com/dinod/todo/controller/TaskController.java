package com.dinod.todo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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


}
