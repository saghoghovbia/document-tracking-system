package com.skillz.dts.handlers;

import com.skillz.dts.dtos.DocumentContainerActivityDto;
import com.skillz.dts.entities.ActivityType;
import com.skillz.dts.entities.DocumentContainer;
import com.skillz.dts.entities.DocumentContainerActivity;
import com.skillz.dts.exceptions.ResourceNotFoundException;
import com.skillz.dts.mappers.DocumentContainerActivityMapper;
import com.skillz.dts.repositories.ActivityTypeRepo;
import com.skillz.dts.repositories.DocumentContainerActivityRepo;
import com.skillz.dts.repositories.DocumentContainerRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class DocumentContainerActivityHandlerImplTest {

    @Mock
    private DocumentContainerActivityRepo containerActivityRepo;

    @Mock
    private DocumentContainerActivityMapper containerActivityMapper;

    @Mock
    private ActivityTypeRepo activityTypeRepo;

    @Mock
    private DocumentContainerRepo documentContainerRepo;

    @InjectMocks
    private DocumentContainerActivityHandlerImpl handler;

    private DocumentContainerActivityDto dto;
    private DocumentContainerActivity entity;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        dto = DocumentContainerActivityDto.builder()
                .activityId(1L)
                .container(100L)
                .activityType("UPLOAD")
                .activityTS(LocalDateTime.now())
                .status("SUCCESS")
                .createUser("admin")
                .updateUser("admin")
                .createDate(LocalDateTime.now())
                .updateDate(LocalDateTime.now())
                .metadata("test metadata")
                .build();

        entity = new DocumentContainerActivity();
        entity.setActivityId(1L);
    }

    @Test
    void testGetAllContainerActivities_shouldReturnMappedList() {
        when(containerActivityRepo.findAll()).thenReturn(List.of(entity));
        when(containerActivityMapper.toDtoList(List.of(entity))).thenReturn(List.of(dto));

        List<DocumentContainerActivityDto> result = handler.getAllContainerActivities();

        assertEquals(1, result.size());
        assertEquals(dto.getActivityId(), result.get(0).getActivityId());
    }

    @Test
    void testGetContainerActivityById_shouldReturnMappedDto() {
        when(containerActivityRepo.findById(1L)).thenReturn(Optional.of(entity));
        when(containerActivityMapper.toDto(entity)).thenReturn(dto);

        DocumentContainerActivityDto result = handler.getContainerActivityById(1L);

        assertEquals(dto.getActivityId(), result.getActivityId());
    }

    @Test
    void testSaveContainerActivity_shouldReturnMappedDto() {
        when(containerActivityMapper.toEntity(dto)).thenReturn(entity);
        when(activityTypeRepo.findByActivityNameIgnoreCase(dto.getActivityType()))
                .thenReturn(Optional.of(new ActivityType()));
        when(documentContainerRepo.findById(dto.getContainer()))
                .thenReturn(Optional.of(new DocumentContainer()));
        when(containerActivityRepo.save(entity)).thenReturn(entity);
        when(containerActivityMapper.toDto(entity)).thenReturn(dto);

        DocumentContainerActivityDto result = handler.saveContainerActivity(dto);

        assertEquals(dto.getActivityId(), result.getActivityId());
    }

    @Test
    void testSaveContainerActivity_shouldThrow_whenActivityTypeNotFound() {
        when(activityTypeRepo.findByActivityNameIgnoreCase(dto.getActivityType()))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            handler.saveContainerActivity(dto);
        });

        assertEquals("Activity Type UPLOAD not found", exception.getMessage());
    }

    @Test
    void testSaveContainerActivity_shouldThrow_whenContainerNotFound() {
        when(activityTypeRepo.findByActivityNameIgnoreCase(dto.getActivityType()))
                .thenReturn(Optional.of(new ActivityType()));
        when(documentContainerRepo.findById(dto.getContainer()))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            handler.saveContainerActivity(dto);
        });

        assertEquals("Document container not found", exception.getMessage());
    }


    @Test
    void testDeleteContainerActivity_shouldDeleteSuccessfully() {
        when(containerActivityRepo.findById(1L)).thenReturn(Optional.of(entity));

        handler.deleteContainerActivity(1L);

        verify(containerActivityRepo, times(1)).delete(entity);
    }
}
