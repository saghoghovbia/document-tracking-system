package com.skillz.dts.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.skillz.dts.dtos.ActivityTypeDto;
import com.skillz.dts.handlers.ActivityTypeHandlerImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;



import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.hasSize;


@WebMvcTest(ActivityTypeController.class)
public class ActivityTypeControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ActivityTypeHandlerImpl handler;

    @Autowired
    private ObjectMapper objectMapper;

    private ActivityTypeDto sampleDto;

    @BeforeEach
    void setup() {
        sampleDto = new ActivityTypeDto();
        sampleDto.setActivityName("REVIEW");
        sampleDto.setActivityDesc("Review Description");
        sampleDto.setCreationDate(LocalDateTime.now());
        sampleDto.setUserId("admin");
    }


    @Test
    void testCreateNewActivityType() throws Exception {
        Mockito.when(handler.createNewActivityType(Mockito.any())).thenReturn(sampleDto);

        mockMvc.perform(post("/api/activity-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.activityName").value("REVIEW"));
    }

    @Test
    void testGetAllActivityTypes_shouldReturn200AndJsonArray() throws Exception {
        Mockito.when(handler.getAllActivityTypes()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/activity-types")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    void testGetActivityTypeByName_found() throws Exception {
        Mockito.when(handler.getActivityTypeByName("REVIEW")).thenReturn(Optional.of(sampleDto));

        mockMvc.perform(get("/api/activity-types/REVIEW"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activityName").value("REVIEW"));
    }

    @Test
    void testGetActivityTypeByName_notFound() throws Exception {
        Mockito.when(handler.getActivityTypeByName("NONEXISTENT")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/activity-types/NONEXISTENT"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testRemoveActivityType() throws Exception {
        Mockito.when(handler.removeActivityType("REVIEW")).thenReturn(sampleDto);

        mockMvc.perform(delete("/api/activity-types/REVIEW"))
                .andExpect(status().isOk());
    }
}