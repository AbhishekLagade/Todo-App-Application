package com.app.todoapp.services;

import com.app.todoapp.models.Task;
import com.app.todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepositary;

    public TaskService(TaskRepository taskRepositary) {
        this.taskRepositary = taskRepositary;
    }

    public List<Task> getAllTasks() {
        return taskRepositary.findAll();
    }

    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepositary.save(task);
    }

    public void deleteTask(Long id) {
        taskRepositary.deleteById(id);

    }

    public void toggleTask(Long id) {
        Task task =taskRepositary.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("invalid Task Id"));
            task .setCompleted(!task.isCompleted());
            taskRepositary.save(task);

    }
}
