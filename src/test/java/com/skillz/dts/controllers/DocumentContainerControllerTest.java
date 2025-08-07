package com.skillz.dts.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.skillz.dts.dtos.DocumentContainerDto;
import com.skillz.dts.entities.ContainerType;
import com.skillz.dts.handlers.IDocumentContainerHandler;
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

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DocumentContainerController.class)
public class DocumentContainerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IDocumentContainerHandler handler;

    @Autowired
    private ObjectMapper objectMapper;

    private DocumentContainerDto sampleDto;

    @BeforeEach
    void setUp() {
        sampleDto = new DocumentContainerDto();
        sampleDto.setContainerId(1L);
        sampleDto.setCreateUser("admin");
        com.skillz.dts.entities.ContainerType type = new com.skillz.dts.entities.ContainerType();
        type.setTypeName("PHYSICAL");
        sampleDto.setContainerType(type);
    }

    @Test

    void testCreateContainer_shouldReturn201() throws Exception {
        Mockito.when(handler.createNewContainer(Mockito.any())).thenReturn(sampleDto);

        mockMvc.perform(post("/api/document-containers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.containerType.typeName").value("PHYSICAL"));
    }

    @Test

    void testGetAllContainers_shouldReturnList() throws Exception {
        Mockito.when(handler.getAllContainers()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/document-containers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test

    void testGetContainersByType_shouldReturnList() throws Exception {
        Mockito.when(handler.getAllContainersByType("PHYSICAL")).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/document-containers/by-type/PHYSICAL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    void testGetContainerById_shouldReturn200() throws Exception {
        Long sampleId = 1L;

        // Build ContainerTypeDto manually
        ContainerType containerType = new ContainerType();
        containerType.setTypeName("INVOICE");
        containerType.setTypeDescription("Invoice Docs");

        // Build DocumentContainerDto manually
        DocumentContainerDto sampleDto = new DocumentContainerDto();
        sampleDto.setContainerId(sampleId);
        sampleDto.setContainerType(containerType);
        sampleDto.setRecEffDate(LocalDateTime.now());
        sampleDto.setRecExpDate(LocalDateTime.now().plusMonths(1));
        sampleDto.setCreateUser("admin");

        Mockito.when(handler.getContainerById(sampleId)).thenReturn(sampleDto);

        mockMvc.perform(get("/api/document-containers/{id}", sampleId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.containerId").value(sampleId));
    }


    @Test
    void testGetContainerById_shouldReturn404() throws Exception {
        Long nonExistentId = 99L;

        Mockito.when(handler.getContainerById(nonExistentId)).thenReturn(null);

        mockMvc.perform(get("/api/document-containers/{id}", nonExistentId))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Container not found"));
    }



    @Test

    void testGetContainersByAuthenticatedUser_shouldReturnList() throws Exception {
        Mockito.when(handler.getContainersFromUser("admin")).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/document-containers/mine"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test

    void testDeleteContainer_shouldReturn204() throws Exception {
        Mockito.when(handler.deleteContainer(1L)).thenReturn(sampleDto);

        mockMvc.perform(delete("/api/document-containers/1"))
                .andExpect(status().isNoContent());
    }

}
