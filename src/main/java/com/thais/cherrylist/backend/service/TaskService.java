package com.thais.cherrylist.backend.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.thais.cherrylist.backend.dto.TaskRequestDto;
import com.thais.cherrylist.backend.dto.TaskResponseDto;
import com.thais.cherrylist.backend.entity.Task;
import com.thais.cherrylist.backend.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;

    public Task getTask(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task " + id + " not found"));
    }

    public List<TaskResponseDto> listTasks() {
        return repository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(task -> new TaskResponseDto(
                        task.getTaskId(),
                        task.getTaskDescription()))
                .toList();
    };

    public TaskResponseDto createTask(TaskRequestDto dto) {
        Task task = new Task();
        task.setTaskDescription(dto.taskDescription());

        Task savedTask = repository.save(task);

        return new TaskResponseDto(
                savedTask.getTaskId(),
                savedTask.getTaskDescription());
    }
}