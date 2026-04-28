package com.thais.cherrylist.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequestDto(

                @NotBlank(message = "Task description cannot be blank") @Size(max = 100, message = "Task description must be at most 100 characters") String taskDescription

) {
}
