package com.skillz.dts.controllers;

import com.skillz.dts.dtos.ContainerTypeDto;
import com.skillz.dts.handlers.ContainerTypeHandlerImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RolesAllowed("ADMIN")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/container-types")
public class ContainerTypeController {

    private final ContainerTypeHandlerImpl containerTypeHandler;

    @Operation( //Operation is for the swagger annotation. The summary and description is the documentation for the annotation
            summary = "Retrieve all container types",
            description = "Returns a list of all container types in the system."
    )
    @ApiResponses(value = { //ApiResponse(s), like operation is for swagger annotation/documentation. It is specifically for the status codes
            @ApiResponse(responseCode = "200", description = "Successfully retrieved container types"),
            @ApiResponse(responseCode = "403", description = "Access denied"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    //@RolesAllowed("ADMIN") //This is for access/permissions.
    @GetMapping
    public ResponseEntity<List<ContainerTypeDto>> getAllContainerTypes() {
        return ResponseEntity.ok(containerTypeHandler.getAllContainerTypes());
    }

    @Operation( //Operation is for the swagger annotation. The summary and description is the documentation for the annotation
            summary = "Retrieve all container types",
            description = "Returns a list of all container types in the system."
    )
    @ApiResponses(value = { //ApiResponse(s), like operation is for swagger annotation/documentation. It is specifically for the status codes
            @ApiResponse(responseCode = "200", description = "Successfully retrieved container types"),
            @ApiResponse(responseCode = "403", description = "Access denied"),
            @ApiResponse(responseCode = "404", description = "Container Type not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    //@RolesAllowed("ADMIN") //This is for access/permissions.
    @GetMapping("/{type}")
    public ResponseEntity<?> getContainerType(@PathVariable String type) {
        ContainerTypeDto returned = containerTypeHandler.getContainerType(type);
        return returned == null ?
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("Container Type not found")
                : ResponseEntity.ok(returned);
    }

    @Operation(
            summary = "Create a new container type",
            description = "Creates and returns a new container type based on input."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Container type created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "403", description = "Access denied"),
            @ApiResponse(responseCode = "409", description = "Container type already exists"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    //@RolesAllowed("ADMIN")
    @PostMapping
    public ResponseEntity<ContainerTypeDto> createContainerType(@RequestBody @Valid ContainerTypeDto dto) {
        return new ResponseEntity<>(containerTypeHandler.createNewContainerType(dto), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete a container type",
            description = "Deletes the specified container type by type name."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Container type deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Missing or invalid type parameter"),
            @ApiResponse(responseCode = "403", description = "Access denied"),
            @ApiResponse(responseCode = "404", description = "Container type not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    //@RolesAllowed("ADMIN")
    @DeleteMapping("/{type}")
    public ResponseEntity<ContainerTypeDto> removeContainerType(@PathVariable String type) {
        return ResponseEntity.ok(containerTypeHandler.removeContainerType(type));
    }
}
