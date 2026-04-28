package com.thais.cherrylist.backend;

import static org.mockito.Mockito.when;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.thais.cherrylist.backend.controller.TaskController;
import com.thais.cherrylist.backend.dto.TaskRequestDto;
import com.thais.cherrylist.backend.dto.TaskResponseDto;
import com.thais.cherrylist.backend.service.TaskService;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateTaskSuccessfully() throws Exception {

        TaskRequestDto request = new TaskRequestDto("Estudar Spring");
        TaskResponseDto response = new TaskResponseDto(1L, "Estudar Spring");

        when(service.createTask(request)).thenReturn(response);

        mockMvc.perform(post("/tasks")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.taskId").value(1L))
                .andExpect(jsonPath("$.taskDescription").value("Estudar Spring"));
    }
}