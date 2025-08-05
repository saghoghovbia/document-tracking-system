package com.skillz.dts.dtos;

import com.skillz.dts.entities.ActivityType;
import com.skillz.dts.entities.DocumentContainer;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
public class DocumentContainerActivityDto implements Serializable {

    private final static long serialVersionUID = 1L;


    private Long activityId;

    @NotNull
    private Long container;

    @NotNull
    private String activityType;

    private LocalDateTime activityTS;

    private String status;

    private String createUser;

    private String updateUser;

    private LocalDateTime createDate;

    private LocalDateTime updateDate;

    private String metadata;
}
