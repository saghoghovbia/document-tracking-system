package com.skillz.dts.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.skillz.dts.dtos.DocumentContainerActivityDto;
import com.skillz.dts.handlers.DocumentContainerActivityHandlerImpl; // TODO: Replace with interface later
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class DocumentContainerActivityControllerTest {

    @Mock
    private DocumentContainerActivityHandlerImpl containerActivityHandler; // TODO: Replace with interface

    @InjectMocks
    private DocumentContainerActivityController containerActivityController;

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    private MockMvc mockMvc() {
        return MockMvcBuilders.standaloneSetup(containerActivityController).build();
    }

    @Test
    void testGetAllContainerActivities_shouldReturn200AndJsonArray() throws Exception {
        DocumentContainerActivityDto dto = DocumentContainerActivityDto.builder()
                .activityId(1L)
                .container(100L)
                .activityType("UPLOAD")
                .activityTS(LocalDateTime.now())
                .status("SUCCESS")
                .createUser("admin")
                .updateUser("admin")
                .createDate(LocalDateTime.now())
                .updateDate(LocalDateTime.now())
                .metadata("sample metadata")
                .build();

        when(containerActivityHandler.getAllContainerActivities()).thenReturn(List.of(dto));

        mockMvc().perform(get("/api/container-activity")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].activityId").value(1L));
    }

    @Test
    void testGetContainerActivityById_shouldReturn200AndJson() throws Exception {
        Long id = 1L;
        DocumentContainerActivityDto dto = DocumentContainerActivityDto.builder()
                .activityId(id)
                .container(100L)
                .activityType("UPLOAD")
                .activityTS(LocalDateTime.now())
                .status("SUCCESS")
                .createUser("admin")
                .updateUser("admin")
                .createDate(LocalDateTime.now())
                .updateDate(LocalDateTime.now())
                .metadata("sample metadata")
                .build();

        when(containerActivityHandler.getContainerActivityById(id)).thenReturn(dto);

        mockMvc().perform(get("/api/container-activity/{id}", id)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activityId").value(id));
    }

    @Test
    void testGetContainerActivityById_shouldReturn404WhenNotFound() throws Exception {
        Long id = 1L;

        when(containerActivityHandler.getContainerActivityById(id)).thenReturn(null);

        mockMvc().perform(get("/api/container-activity/{id}", id)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Container Activity not found"));
    }


    @Test
    void testCreateNewContainerActivity_shouldReturn201() throws Exception {
        DocumentContainerActivityDto dto = DocumentContainerActivityDto.builder()
                .activityId(1L)
                .container(100L)
                .activityType("UPLOAD")
                .activityTS(LocalDateTime.now())
                .status("SUCCESS")
                .createUser("admin")
                .updateUser("admin")
                .createDate(LocalDateTime.now())
                .updateDate(LocalDateTime.now())
                .metadata("sample metadata")
                .build();

        when(containerActivityHandler.saveContainerActivity(dto)).thenReturn(dto);

        mockMvc().perform(post("/api/container-activity")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.activityId").value(dto.getActivityId()));
    }

    @Test
    void testDeleteContainerActivity_shouldReturn204() throws Exception {
        Long id = 1L;

        doNothing().when(containerActivityHandler).deleteContainerActivity(id);

        mockMvc().perform(delete("/api/container-activity/{id}", id))
                .andExpect(status().isNoContent());
    }
}
