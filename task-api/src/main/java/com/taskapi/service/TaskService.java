package com.taskapi.service;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.taskapi.dto.TaskRequest;
import com.taskapi.model.Task;
import com.taskapi.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task findById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    public Task create(TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        task.setCreatedAt(Instant.now());
        return taskRepository.save(task);
    }

    public Task update(Long id, TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        return taskRepository.update(id, task).orElse(null);
    }

    public boolean deleteById(Long id) {
        return taskRepository.deleteById(id);
    }
}
