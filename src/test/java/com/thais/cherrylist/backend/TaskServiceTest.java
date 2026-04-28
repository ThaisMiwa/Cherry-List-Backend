package com.thais.cherrylist.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.thais.cherrylist.backend.dto.TaskRequestDto;
import com.thais.cherrylist.backend.dto.TaskResponseDto;
import com.thais.cherrylist.backend.entity.Task;
import com.thais.cherrylist.backend.repository.TaskRepository;
import com.thais.cherrylist.backend.service.TaskService;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService taskService;

    @Test
    @DisplayName("Should create a new task successfully")
    public void CreateTask() {

        TaskRequestDto dto = new TaskRequestDto("Test task description");
        Task task = new Task();
        task.setTaskId(1L);
        task.setTaskDescription("Estudar Spring");

        when(repository.save(any(Task.class))).thenReturn(task);

        TaskResponseDto response = taskService.createTask(dto);

        assertEquals(1L, response.taskId());
        assertEquals("Estudar Spring", response.taskDescription());

        verify(repository).save(any(Task.class));

    }
}
