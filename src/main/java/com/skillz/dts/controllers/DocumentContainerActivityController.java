package com.skillz.dts.controllers;

import com.skillz.dts.dtos.DocumentContainerActivityDto;
import com.skillz.dts.handlers.DocumentContainerActivityHandlerImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/container-activity")
public class DocumentContainerActivityController {

    private final DocumentContainerActivityHandlerImpl containerActivityHandler;


    @Operation(summary = "Get all container activity records")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved all container activity records"),
            @ApiResponse(responseCode = "500", description = "Server error while retrieving container activity records")
    })
    @GetMapping
    public ResponseEntity<List<DocumentContainerActivityDto>>getAllContainerActivities(){
        return ResponseEntity.ok(containerActivityHandler.getAllContainerActivities());
    }

    @Operation(summary = "Get a container activity record by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved container activity"),
            @ApiResponse(responseCode = "404", description = "Container activity not found"),
            @ApiResponse(responseCode = "500", description = "Server error while retrieving container activity")
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> getContainerActivityById(@PathVariable Long id){
        DocumentContainerActivityDto containerActivity = containerActivityHandler.getContainerActivityById(id);

        return containerActivity != null
                ? ResponseEntity.ok(containerActivity)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Container Activity not found");
    }


    @Operation(summary = "Create a new container activity record")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Container activity created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "500", description = "Server error while creating container activity")
    })
    @PostMapping
    public ResponseEntity<DocumentContainerActivityDto> createNewContainerActivity(@Valid @RequestBody DocumentContainerActivityDto containerActivityDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(containerActivityHandler.saveContainerActivity(containerActivityDto));
    }

    @Operation(summary = "Delete a container activity by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Container activity deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Container activity not found"),
            @ApiResponse(responseCode = "500", description = "Server error while deleting container activity")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContainerActivity(@PathVariable Long id) {
        containerActivityHandler.deleteContainerActivity(id);
        return ResponseEntity.noContent().build();
    }
}
