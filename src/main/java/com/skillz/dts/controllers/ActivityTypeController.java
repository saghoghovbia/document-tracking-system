package com.skillz.dts.controllers;

import com.skillz.dts.dtos.ActivityTypeDto;
import com.skillz.dts.handlers.ActivityTypeHandlerImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RolesAllowed("ADMIN")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/activity-types")
public class ActivityTypeController {
    private final ActivityTypeHandlerImpl activityTypeHandler;

    @Operation(summary = "Get all activity types", description = "Returns a list of activity types")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the activity types"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public ResponseEntity<List<ActivityTypeDto>> getAllActivityTypes(){
        System.out.println("=== CONTROLLER HIT ===");
        List<ActivityTypeDto> allActivityTypes = activityTypeHandler.getAllActivityTypes();
        return ResponseEntity.ok(allActivityTypes);
    }

    @Operation(summary = "Get activity type by name", description = "Returns a single activity type by its name")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the activity type"),
            @ApiResponse(responseCode = "404", description = "Activity type not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping(value = "/{name}", produces = MediaType.APPLICATION_JSON_VALUE, headers = "Accept=application/json")
    public ResponseEntity <ActivityTypeDto> getActivityTypeByName(@PathVariable String name){
        return activityTypeHandler.getActivityTypeByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get the activity type's description", description = "Returns the description of the queried activity type")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the activity type"),
            @ApiResponse(responseCode = "404", description = "Activity type not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")

    })
    @GetMapping(value = "/description", produces = MediaType.APPLICATION_JSON_VALUE, headers = "Accept=application/json")
    public ResponseEntity<String> getActivityTypeDescription(@RequestParam String name) {
        return ResponseEntity.ok(activityTypeHandler.getDescriptionByActivityName(name));
    }

    @Operation(summary = "Create activity type", description = "Creates a new activity type")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Activity type created"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping(value ="", produces = MediaType.APPLICATION_JSON_VALUE, headers = "Accept=application/json")
    public ResponseEntity<?> createNewActivityType(@RequestBody @Valid ActivityTypeDto dto){ //Valid enables the validations on the DTO (@NotBlank/NotNull
        System.out.println("=== CONTROLLER HIT ===");
        return ResponseEntity.status(HttpStatus.CREATED).body(activityTypeHandler.createNewActivityType(dto));
    }

    @Operation(summary = "Delete activity type", description = "Removes an existing activity type")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Activity type removed"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @DeleteMapping(value ="/{name}", produces = MediaType.APPLICATION_JSON_VALUE, headers = "Accept=application/json")
    public ResponseEntity<?> removeActivityType(@PathVariable String name){
        System.out.println("=== CONTROLLER HIT ===");
        ActivityTypeDto removed = activityTypeHandler.removeActivityType(name);
        return removed == null ?
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("Activity type not found: " + name) :
                ResponseEntity.noContent().build();

    }


}
