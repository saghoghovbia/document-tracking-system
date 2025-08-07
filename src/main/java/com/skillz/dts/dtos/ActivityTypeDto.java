package com.skillz.dts.dtos;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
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

    private LocalDateTime creationDate;

    private String createUserId;

    private String updateUser;

    private LocalDateTime dateEffc;

    private LocalDateTime dateExp;


//        this.dateUpdated = LocalDateTime.now(); TODO add an update variable later


}
