package com.thais.cherrylist.backend.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.thais.cherrylist.backend.dto.TaskResponseDto;
import com.thais.cherrylist.backend.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskResponseDto> listTasks() {
        return repository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(task -> new TaskResponseDto(
                        task.getTaskId(),
                        task.getTaskDescription()))
                .toList();
    }
}