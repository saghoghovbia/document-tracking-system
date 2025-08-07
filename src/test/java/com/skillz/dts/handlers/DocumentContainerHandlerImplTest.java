package com.skillz.dts.handlers;

import com.skillz.dts.dtos.DocumentContainerDto;
import com.skillz.dts.entities.DocumentContainer;
import com.skillz.dts.entities.ContainerType;
import com.skillz.dts.mappers.DocumentContainerMapperImpl;
import com.skillz.dts.repositories.ContainerTypeRepo;
import com.skillz.dts.repositories.DocumentContainerRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class DocumentContainerHandlerImplTest {

    private DocumentContainerRepo repo;
    private DocumentContainerMapperImpl mapper;
    private DocumentContainerHandlerImpl handler;
    private ContainerTypeRepo typeRepo;

    @BeforeEach
    void setup() {
        repo = mock(DocumentContainerRepo.class);
        mapper = mock(DocumentContainerMapperImpl.class);
        typeRepo = mock(ContainerTypeRepo.class);
        handler = new DocumentContainerHandlerImpl(repo, mapper, typeRepo);
    }

    @Test
    void testGetAllContainers_shouldReturnMappedList() {
        List<DocumentContainer> containers = List.of(new DocumentContainer());
        List<DocumentContainerDto> dtos = List.of(new DocumentContainerDto());

        when(repo.findAll()).thenReturn(containers);
        when(mapper.toDtos(containers)).thenReturn(dtos);

        List<DocumentContainerDto> result = handler.getAllContainers();

        assertThat(result).isEqualTo(dtos);
        verify(repo).findAll();
        verify(mapper).toDtos(containers);
    }

    @Test
    void testGetAllContainersByType_shouldFilterAndMap() {
        ContainerType containerType = new ContainerType();
        containerType.setTypeName("Invoice");

        DocumentContainer doc = new DocumentContainer();
        doc.setContainerType(containerType);

        when(repo.findAll()).thenReturn(List.of(doc));
        when(mapper.toDto(doc)).thenReturn(new DocumentContainerDto());

        List<DocumentContainerDto> result = handler.getAllContainersByType("invoice");

        assertThat(result).hasSize(1);
        verify(repo).findAll();
        verify(mapper).toDto(doc);
    }

    @Test
    void testGetContainerById_found_returnsMappedDto() {
        DocumentContainer entity = new DocumentContainer();
        DocumentContainerDto dto = new DocumentContainerDto();

        when(repo.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        DocumentContainerDto result = handler.getContainerById(1L);

        assertThat(result).isEqualTo(dto);
    }

    @Test
    void testGetContainerById_notFound_returnsNull() {
        when(repo.findById(999L)).thenReturn(Optional.empty());

        DocumentContainerDto result = handler.getContainerById(999L);

        assertThat(result).isNull();
    }

    @Test
    void testCreateNewContainer_shouldReturnDto() {
        // Arrange
        DocumentContainerDto inputDto = new DocumentContainerDto();
        inputDto.setCreateUser("admin");

        ContainerType containerType = new ContainerType();
        containerType.setTypeName("INVOICE");
        inputDto.setContainerType(containerType);

        DocumentContainer mockEntity = new DocumentContainer();

        // Required: mock containerTypeRepo to return a type
        when(typeRepo.findById("INVOICE")).thenReturn(Optional.of(containerType));

        // Mock mapper and save
        when(mapper.toEntity(inputDto)).thenReturn(mockEntity);
        when(repo.save(mockEntity)).thenReturn(mockEntity);
        when(mapper.toDto(mockEntity)).thenReturn(inputDto);

        // Act
        DocumentContainerDto result = handler.createNewContainer(inputDto);

        // Assert
        assertThat(result).isEqualTo(inputDto);
        verify(typeRepo).findById("INVOICE");
        verify(mapper).toEntity(inputDto);
        verify(repo).save(mockEntity);
        verify(mapper).toDto(mockEntity);
    }



    @Test
    void testGetContainersFromUser_shouldReturnMappedList() {
        DocumentContainer doc = new DocumentContainer();
        doc.setCreateUser("admin");

        when(repo.findAll()).thenReturn(List.of(doc));
        when(mapper.toDto(doc)).thenReturn(new DocumentContainerDto());

        List<DocumentContainerDto> result = handler.getContainersFromUser("admin");

        assertThat(result).hasSize(1);
        verify(mapper).toDto(doc);
    }

    @Test
    void testDeleteContainer_shouldReturnMappedDto() {
        // Arrange
        DocumentContainerDto dto = new DocumentContainerDto();
        dto.setContainerId(1L);

        DocumentContainer entity = new DocumentContainer();
        entity.setContainerId(1L);

        // Spy handler to mock getContainerById
        DocumentContainerHandlerImpl handlerSpy = Mockito.spy(handler);

        Mockito.doReturn(dto).when(handlerSpy).getContainerById(1L); //

        // Mock mapper and repo interactions
        Mockito.when(mapper.toEntity(dto)).thenReturn(entity);

        // Act
        DocumentContainerDto result = handlerSpy.deleteContainer(1L);

        // Assert
        assertThat(result).isEqualTo(dto);
        Mockito.verify(repo).delete(entity);
    }
}
