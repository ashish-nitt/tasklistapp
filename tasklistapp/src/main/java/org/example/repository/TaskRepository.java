package org.example.repository;

import org.example.model.Task;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class TaskRepository {
    private static AtomicInteger counter = new AtomicInteger(0);
    private static List<Task> taskList = new CopyOnWriteArrayList<>();
    public List<Task> getTaskList() {
        return taskList;
    }
    public Task addTask(Task task) {
        task.setId(counter.incrementAndGet());
        taskList.add(task);
        return task;
    }
    public Task getTask(Integer id) {
        return taskList.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }
    public void removeTask(Integer taskId) {
        if (taskId != null) {
            Task task = getTask(taskId);
            if (task != null) {
                taskList.remove(task);
            }
        }
    }

    public Task updateTask(Integer id, Task task) {
        if (id != null) {
            Task dbTask = getTask(id);
            if (dbTask != null) {
                dbTask.setTaskName(task.getTaskName());
                dbTask.setStatus(task.getStatus());
                dbTask.setTaskDescription(task.getTaskDescription());
                return dbTask;
            }
        }
        return null;
    }
}
