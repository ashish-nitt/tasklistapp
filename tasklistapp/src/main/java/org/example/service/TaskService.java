package org.example.service;

import org.example.model.Task;
import org.example.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    TaskRepository taskRepository;

    public List<Task> getTaskList() {
        return taskRepository.getTaskList();
    }
    public Task addTask(Task task) {
       return taskRepository.addTask(task);
    }
    public Task getTask(Integer id) {
        return taskRepository.getTask(id);
    }
    public Task updateTask(Integer id, Task task) {
        return taskRepository.updateTask(id, task);
    }
    public void removeTask(Integer taskId) {
        taskRepository.removeTask(taskId);
    }
}
