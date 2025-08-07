package com.skillz.dts.mappers;

import com.skillz.dts.dtos.DocumentContainerDto;
import com.skillz.dts.entities.DocumentContainer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DocumentContainerMapper {

    @Mapping(target = "containerId", ignore = true)
    DocumentContainer toEntity(DocumentContainerDto dto);

    DocumentContainerDto toDto(DocumentContainer entity);

    List<DocumentContainer> toEntities(List<DocumentContainerDto> dtos);

    List<DocumentContainerDto> toDtos(List<DocumentContainer> entities);
}
