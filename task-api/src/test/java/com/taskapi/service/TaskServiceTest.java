package com.taskapi.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.taskapi.dto.TaskRequest;
import com.taskapi.exception.TaskNotFoundException;
import com.taskapi.model.Task;
import com.taskapi.repository.TaskRepository;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService(new TaskRepository());
    }

    private TaskRequest request(String title) {
        TaskRequest request = new TaskRequest();
        request.setTitle(title);
        request.setDescription("descripcion");
        request.setCompleted(false);
        return request;
    }

    @Test
    void createAssignsIncrementingIds() {
        Task first = taskService.create(request("Primera tarea"));
        Task second = taskService.create(request("Segunda tarea"));

        assertThat(first.getId()).isEqualTo(1L);
        assertThat(second.getId()).isEqualTo(2L);
    }

    @Test
    void findAllReturnsAllCreatedTasks() {
        taskService.create(request("Tarea A"));
        taskService.create(request("Tarea B"));

        assertThat(taskService.findAll()).hasSize(2);
    }

    @Test
    void findByIdThrowsWhenMissing() {
        assertThatThrownBy(() -> taskService.findById(99L))
                .isInstanceOf(TaskNotFoundException.class);
    }

    @Test
    void updateReplacesFieldsAndPreservesIdAndCreatedAt() {
        Task created = taskService.create(request("Original"));

        TaskRequest updateRequest = request("Actualizada");
        updateRequest.setCompleted(true);
        Task updated = taskService.update(created.getId(), updateRequest);

        assertThat(updated.getId()).isEqualTo(created.getId());
        assertThat(updated.getCreatedAt()).isEqualTo(created.getCreatedAt());
        assertThat(updated.getTitle()).isEqualTo("Actualizada");
        assertThat(updated.isCompleted()).isTrue();
    }

    @Test
    void updateThrowsWhenMissing() {
        assertThatThrownBy(() -> taskService.update(99L, request("Actualizada")))
                .isInstanceOf(TaskNotFoundException.class);
    }

    @Test
    void deleteRemovesTask() {
        Task created = taskService.create(request("Para borrar"));

        taskService.deleteById(created.getId());

        assertThatThrownBy(() -> taskService.findById(created.getId()))
                .isInstanceOf(TaskNotFoundException.class);
    }

    @Test
    void deleteThrowsWhenMissing() {
        assertThatThrownBy(() -> taskService.deleteById(99L))
                .isInstanceOf(TaskNotFoundException.class);
    }
}
