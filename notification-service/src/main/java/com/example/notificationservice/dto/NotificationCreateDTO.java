package com.example.notificationservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificationCreateDTO {
    @NotBlank
    private String title;
    @NotBlank
    private String content;
    @NotBlank
    private String type; // SYSTEM / COURSE / GRADE
}
