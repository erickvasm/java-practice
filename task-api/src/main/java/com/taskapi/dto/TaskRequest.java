package com.taskapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TaskRequest {

    @NotBlank(message = "title es obligatorio")
    @Size(max = 120, message = "title no puede superar 120 caracteres")
    private String title;

    @Size(max = 500, message = "description no puede superar 500 caracteres")
    private String description;

    private boolean completed;
}
