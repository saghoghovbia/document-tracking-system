package com.skillz.dts.handlers;

import com.skillz.dts.dtos.ContainerTypeDto;
import com.skillz.dts.entities.ContainerType;
import com.skillz.dts.mappers.ContainerTypeMapper;
import com.skillz.dts.repositories.ContainerTypeRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class ContainerTypeHandlerImplTest {

    @Mock
    private ContainerTypeRepo repository;

    @Mock
    private ContainerTypeMapper mapper;

    private ContainerTypeHandlerImpl handler;

    @BeforeEach
    void setUp() {
        handler = new ContainerTypeHandlerImpl(repository, mapper);
    }

    @Test
    void testGetAllContainerTypes_returnsMappedDtos() {
        ContainerType entity = new ContainerType();
        entity.setTypeName("DOC");

        ContainerTypeDto dto = new ContainerTypeDto();
        dto.setTypeName("DOC");

        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        List<ContainerTypeDto> result = handler.getAllContainerTypes();

        assertEquals(1, result.size());
        assertEquals("DOC", result.get(0).getTypeName());
    }

    @Test
    void testCreateNewContainerType_savesEntityAndReturnsDto() {
        ContainerTypeDto dto = new ContainerTypeDto();
        dto.setTypeName("SIGN");

        ContainerType entity = new ContainerType();
        entity.setTypeName("SIGN");

        when(mapper.toEntity(dto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(dto);

        ContainerTypeDto result = handler.createNewContainerType(dto);

        assertEquals("SIGN", result.getTypeName());
    }

    @Test
    void testRemoveContainerType_deletesAndReturnsDto() {
        String type = "ARCHIVE";

        ContainerType entity = new ContainerType();
        entity.setTypeName(type);

        ContainerTypeDto dto = new ContainerTypeDto();
        dto.setTypeName(type);

        when(repository.findById(type)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        ContainerTypeDto result = handler.removeContainerType(type);

        verify(repository).delete(entity);
        assertEquals("ARCHIVE", result.getTypeName());
    }

    @Test
    void testRemoveContainerType_notFound_throwsException() {
        String type = "MISSING";

        when(repository.findById(type)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> handler.removeContainerType(type));
    }
}

