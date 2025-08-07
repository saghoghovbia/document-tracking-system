package com.skillz.dts.handlers;

import com.skillz.dts.dtos.ActivityTypeDto;
import com.skillz.dts.entities.ActivityType;
import com.skillz.dts.mappers.ActivityTypeMapper;
import com.skillz.dts.mappers.ActivityTypeMapperImpl;
import com.skillz.dts.repositories.ActivityTypeRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ActivityTypeHandlerImplTest {

    private ActivityTypeRepo activityTypeRepo;
    private ActivityTypeMapperImpl activityTypeMapper;
    private ActivityTypeHandlerImpl handler;

    @BeforeEach
    void setUp() {
        activityTypeRepo = mock(ActivityTypeRepo.class);
        activityTypeMapper = mock(ActivityTypeMapperImpl.class);
        handler = new ActivityTypeHandlerImpl(activityTypeRepo, activityTypeMapper);
    }

    @Test
    void getAllActivityTypes_returnsMappedList() { //Junit tests
        List<ActivityType> entities = Arrays.asList(new ActivityType(), new ActivityType());
        List<ActivityTypeDto> dtos = Arrays.asList(new ActivityTypeDto(), new ActivityTypeDto());

        when(activityTypeRepo.findAll()).thenReturn(entities);
        when(activityTypeMapper.toDtos(entities)).thenReturn(dtos);

        List<ActivityTypeDto> result = handler.getAllActivityTypes();

        assertEquals(dtos.size(), result.size());
        verify(activityTypeRepo).findAll();
        verify(activityTypeMapper).toDtos(entities);
    }

    @Test
    void getActivityTypeByName_found_returnsDto() {
        String name = "REVIEW";
        ActivityType entity = new ActivityType();
        ActivityTypeDto dto = new ActivityTypeDto();

        when(activityTypeRepo.findByActivityNameIgnoreCase(name)).thenReturn(Optional.of(entity));
        when(activityTypeMapper.toDto(entity)).thenReturn(dto);

        Optional<ActivityTypeDto> result = handler.getActivityTypeByName(name);

        assertTrue(result.isPresent());
        assertEquals(dto, result.get());
    }

    @Test
    void getActivityTypeByName_notFound_returnsEmpty() {
        when(activityTypeRepo.findByActivityNameIgnoreCase("UNKNOWN")).thenReturn(Optional.empty());
        Optional<ActivityTypeDto> result = handler.getActivityTypeByName("UNKNOWN");
        assertFalse(result.isPresent());
    }

    @Test
    void getDescriptionByActivityName_found_returnsDescription() {
        ActivityType type = new ActivityType();
        type.setActivityDesc("Test Description");

        when(activityTypeRepo.findByActivityNameIgnoreCase("REVIEW")).thenReturn(Optional.of(type));

        String desc = handler.getDescriptionByActivityName("REVIEW");
        assertEquals("Test Description", desc);
    }

    @Test
    void getDescriptionByActivityName_notFound_returnsFallback() {
        when(activityTypeRepo.findByActivityNameIgnoreCase("MISSING")).thenReturn(Optional.empty());
        String result = handler.getDescriptionByActivityName("MISSING");
        assertEquals("Description not found", result);
    }

    @Test
    void createNewActivityType_savesAndReturnsMapped() {
        ActivityTypeDto dto = new ActivityTypeDto();
        ActivityType entity = new ActivityType();

        when(activityTypeMapper.toEntity(dto)).thenReturn(entity);
        when(activityTypeRepo.save(entity)).thenReturn(entity);
        when(activityTypeMapper.toDto(entity)).thenReturn(dto);

        ActivityTypeDto result = handler.createNewActivityType(dto);
        assertEquals(dto, result);
    }

    @Test
    void removeActivityType_found_deletesAndReturnsDto() {
        String name = "DELETE_ME";
        ActivityType entity = new ActivityType();
        ActivityTypeDto dto = new ActivityTypeDto();

        when(activityTypeRepo.findByActivityNameIgnoreCase(name)).thenReturn(Optional.of(entity));
        when(activityTypeMapper.toDto(entity)).thenReturn(dto);
        when(activityTypeMapper.toEntity(dto)).thenReturn(entity);

        ActivityTypeDto result = handler.removeActivityType(name);

        assertNotNull(result);
        verify(activityTypeRepo).delete(entity);
    }

    @Test
    void removeActivityType_notFound_returnsNull() {
        when(activityTypeRepo.findByActivityNameIgnoreCase("404")).thenReturn(Optional.empty());
        ActivityTypeDto result = handler.removeActivityType("404");
        assertNull(result);
    }
}
