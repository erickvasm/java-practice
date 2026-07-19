package com.taskapi.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.taskapi.dto.TaskRequest;
import com.taskapi.model.Task;
import com.taskapi.repository.TaskRepository;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void findByIdReturnsTaskWhenRepositoryHasIt() {
        Task task = new Task(1L, "Comprar leche", "2 litros", false, null);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task result = taskService.findById(1L);

        assertThat(result).isEqualTo(task);
    }

    @Test
    void findByIdReturnsNullWhenRepositoryDoesNotHaveIt() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        Task result = taskService.findById(99L);

        assertThat(result).isNull();
    }

    @Test
    void createDelegatesToRepositorySave() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Comprar pan");
        request.setDescription("integral");
        when(taskRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Task result = taskService.create(request);

        assertThat(result.getTitle()).isEqualTo("Comprar pan");
        verify(taskRepository).save(any());
    }
}
