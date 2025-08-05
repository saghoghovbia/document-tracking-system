package com.skillz.dts.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ContainerTypeDto implements Serializable {

    private final static Long Serialized = 1L;

    @NotBlank(message = "Container Type name is required") //Not blank (used for strings specifically) cleans up the controller by having the validation here
    private String typeName;

    @NotBlank(message = "Container Type description is required")
    private String typeDescription;

    @NotNull(message = "Creation date is required") //Not null, same function as not blank but used for things other than and including strings
    private LocalDateTime creationDate; //TODO probably make this come in from the backend

    @NotBlank(message = "User is required")
    private String createUserId; //TODO make sure this come in from the backend and not the front end

    private String updateUserId;

    private LocalDateTime dateEffective;

    private LocalDateTime dateExpired;
}
