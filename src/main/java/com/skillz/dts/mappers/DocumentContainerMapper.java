package com.skillz.dts.mappers;

import com.skillz.dts.dtos.DocumentContainerDto;
import com.skillz.dts.entities.DocumentContainer;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DocumentContainerMapper {

    DocumentContainer toEntity(DocumentContainerDto dto);

    DocumentContainerDto toDto(DocumentContainer entity);

    List<DocumentContainer> toEntities(List<DocumentContainerDto> dtos);

    List<DocumentContainerDto> toDtos(List<DocumentContainer> entities);
}
