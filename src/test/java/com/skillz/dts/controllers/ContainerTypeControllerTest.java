package com.skillz.dts.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.skillz.dts.dtos.ContainerTypeDto;
import com.skillz.dts.handlers.ContainerTypeHandlerImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContainerTypeController.class)
public class ContainerTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ContainerTypeHandlerImpl handler;

    @Autowired
    private ObjectMapper objectMapper;

    private ContainerTypeDto sampleDto;

    @BeforeEach
    void setUp() {
        sampleDto = new ContainerTypeDto();
        sampleDto.setTypeName("PHYSICAL");
        sampleDto.setTypeDescription("Physical Container");
        sampleDto.setCreationDate(java.time.LocalDateTime.now());
        sampleDto.setCreateUserId("admin");
    }

    @Test

    void testCreateContainerType_returnsCreated() throws Exception {
        Mockito.when(handler.createNewContainerType(Mockito.any())).thenReturn(sampleDto);

        mockMvc.perform(post("/api/container-types")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.typeName").value("PHYSICAL"));
    }

    @Test

    void testGetAllContainerTypes_returnsOkWithData() throws Exception {
        Mockito.when(handler.getAllContainerTypes()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/container-types"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test

    void testRemoveContainerType_returnsOk() throws Exception {
        Mockito.when(handler.removeContainerType("PHYSICAL")).thenReturn(sampleDto);
        ;

        mockMvc.perform(delete("/api/container-types/PHYSICAL"))
                .andExpect(status().isOk());
    }
}
