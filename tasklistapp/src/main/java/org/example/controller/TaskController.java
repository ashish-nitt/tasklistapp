package org.example.controller;

import org.example.model.Task;
import org.example.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class TaskController {
    @Autowired
    TaskService taskService;

    @GetMapping("tasks/{id}")
    Task getTask(@PathVariable("id") Integer id) {
        return taskService.getTask(id);
    }

    @PostMapping("Tasks")
    Task createTask(@RequestBody Task task) {
        return taskService.addTask(task);
    }

    @PutMapping("Tasks/{id}")
    Task updateTask(@PathVariable("id") Integer id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("Tasks/{id}")
    void deleteTask(@PathVariable("id") Integer id) {
        taskService.removeTask(id);
    }
}
