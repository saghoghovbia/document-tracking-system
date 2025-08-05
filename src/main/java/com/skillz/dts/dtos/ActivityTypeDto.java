package com.skillz.dts.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.time.LocalDateTime;

@Slf4j
@Data
public class ActivityTypeDto implements Serializable {

    private final static long serialVersionUID = 1L;

    @NotBlank(message = "Activity name is required")
    private String activityName;

    @NotBlank(message = "Activity description is required")
    private String activityDesc;

    @NotNull(message = "Creation date is required")
    private LocalDateTime creationDate;

    @NotBlank(message = "User ID is required")
    private String userId;

    private String updateUser;

    private LocalDateTime dateEffc;

    private LocalDateTime dateExp;
}
