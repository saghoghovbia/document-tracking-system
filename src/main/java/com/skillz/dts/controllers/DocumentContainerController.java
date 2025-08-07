package com.skillz.dts.controllers;

import com.skillz.dts.dtos.DocumentContainerDto;
import com.skillz.dts.handlers.IDocumentContainerHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RolesAllowed("ADMIN")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/document-containers")
public class DocumentContainerController {

    private final IDocumentContainerHandler handler;

    @GetMapping

    @Operation(summary = "Get all document containers")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden")
    })
    public ResponseEntity<List<DocumentContainerDto>> getAllDocumentContainers() {
        return ResponseEntity.ok(handler.getAllContainers());
    }

    @GetMapping("/by-type/{type}")
    //@RolesAllowed("ADMIN")
    @Operation(summary = "Get containers by container type")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved filtered list"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden")
    })
    public ResponseEntity<List<DocumentContainerDto>> getContainersByType(@PathVariable String type) {
        return ResponseEntity.ok(handler.getAllContainersByType(type));
    }

    @GetMapping("/{id}")// TODO change endpoint
    //@RolesAllowed("ADMIN")
    @Operation(summary = "Get containers created by the currently authenticated user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved container"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Container not found")

    })
    public ResponseEntity<?> getContainersByAuthenticatedUser(@PathVariable Long id) {
         DocumentContainerDto documentContainer =  handler.getContainerById(id);

         return documentContainer != null
                 ? ResponseEntity.ok(documentContainer)
                 : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Container not found");
    }

    @GetMapping("/mine")// TODO change endpoint
    //@RolesAllowed("ADMIN")
    @Operation(summary = "Get containers created by the currently authenticated user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved user's containers"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden")
    })
    public ResponseEntity<List<DocumentContainerDto>> getContainersByAuthenticatedUser() {
        String userId = "admin"; //TODO fix and get rid of this
        return ResponseEntity.ok(handler.getContainersFromUser(userId));
    }

    @PostMapping
    //@RolesAllowed("ADMIN")
    @Operation(summary = "Create a new document container")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Container created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden")
    })
    public ResponseEntity<DocumentContainerDto> createContainer(@Valid @RequestBody DocumentContainerDto dto) {
        DocumentContainerDto created = handler.createNewContainer(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    //@RolesAllowed("ADMIN")
    @Operation(summary = "Delete a document container by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Container deleted successfully"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden"),
            @ApiResponse(responseCode = "404", description = "Container not found")
    })
    public ResponseEntity<?> deleteDocumentContainer(@PathVariable Long id) {//TODO for testing, return something...the object
        DocumentContainerDto deletedContainer = handler.deleteContainer(id);
        return deletedContainer != null
                ? ResponseEntity.noContent().build()
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Container does not exist");
    }
}
