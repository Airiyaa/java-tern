package com.example.logservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OperationLogCreateDTO {
    @NotNull
    private Long userId;
    @NotBlank
    private String serviceName;
    @NotBlank
    private String operation;
    @NotBlank
    private String requestPath;
    @NotBlank
    private String method;
}
