package com.skillz.dts.mappers;

import com.skillz.dts.dtos.ActivityTypeDto;
import com.skillz.dts.entities.ActivityType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ActivityTypeMapper {

    ActivityTypeDto toDto(ActivityType entity);

    ActivityType toEntity(ActivityTypeDto dto);

    List<ActivityTypeDto> toDtos(List<ActivityType> entities);

    List<ActivityType> toEntities(List<ActivityTypeDto> dtos);
}
