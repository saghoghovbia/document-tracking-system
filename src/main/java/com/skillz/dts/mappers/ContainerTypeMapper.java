package com.skillz.dts.mappers;

import com.skillz.dts.dtos.ContainerTypeDto;
import com.skillz.dts.entities.ContainerType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContainerTypeMapper {
    ContainerTypeDto toDto(ContainerType containerType);

    ContainerType toEntity(ContainerTypeDto dto);

    List<ContainerTypeDto> toDtos(List<ContainerType> entities);

    List<ContainerType> toEntities(List<ContainerTypeDto> dtos);
}

