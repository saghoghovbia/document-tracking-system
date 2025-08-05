package com.skillz.dts.dtos;

import com.skillz.dts.entities.ContainerType;
import com.skillz.dts.entities.DocumentContainer;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class DocumentContainerDto implements Serializable {

    private final static long serialVersionUID = 1L;

    //Set by sequencer in schema
    private Long containerId;

    @NotNull(message = "Container must have an associated type")
    private ContainerType containerType;


    private DocumentContainer parent;

    private String createUser; //I think I am going to assign the user value through the service layer

    private LocalDateTime recEffDate;

    private LocalDateTime recExpDate;
}
