package com.thais.cherrylist.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.thais.cherrylist.backend.dto.TaskResponseDto;
import com.thais.cherrylist.backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public List<TaskResponseDto> listTasks() {
        return taskService.listTasks();
    }
}
