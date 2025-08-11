package com.tasksapp.tasks.service;

import com.tasksapp.tasks.dto.TaskDto;
import com.tasksapp.tasks.model.Task;
import com.tasksapp.tasks.repository.TaskRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public Map<String, List<Task>> getTasks() {
        Map<String, List<Task>> tasks = new HashMap<>();
        tasks.put("tasks", taskRepository.findAll());

        return tasks;
    }

    @Transactional
    public Map<String, String> createTask(TaskDto taskBody) {
        Task task = new Task();
        String title = taskBody.getTitle();
        task.setTitle(title);
        taskRepository.save(task);

        return responseMessage("Task created !");
    }

    @Transactional
    public Map<String, String> deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);

        return responseMessage("Task deleted !");
    }

    @Transactional
    public Map<String, String> updateTask(Long taskId, TaskDto taskBody) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->  new IllegalArgumentException("Task not found"));

        if (!task.getTitle().equals(taskBody.getTitle()) && taskBody.getTitle() != null) {
            task.setTitle(taskBody.getTitle());
        }

        if (task.isDone() != taskBody.isDone()) {
            task.setDone(taskBody.isDone());
        }

        taskRepository.save(task);

        return responseMessage("Task updated !");
    }

    private Map<String, String> responseMessage(String message) {
        Map<String, String> response = new HashMap<>();
        response.put("message", message);

        return response;
    }
}
