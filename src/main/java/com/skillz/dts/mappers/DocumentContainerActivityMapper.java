package com.skillz.dts.mappers;

import com.skillz.dts.dtos.DocumentContainerActivityDto;
import com.skillz.dts.entities.ActivityType;
import com.skillz.dts.entities.DocumentContainer;
import com.skillz.dts.entities.DocumentContainerActivity;
import com.skillz.dts.repositories.ActivityTypeRepo;
import com.skillz.dts.repositories.DocumentContainerRepo;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class DocumentContainerActivityMapper {

    @Autowired
    protected DocumentContainerRepo containerRepo;

    @Autowired
    protected ActivityTypeRepo activityTypeRepo;

    // ENTITY → DTO
    @Mapping(source = "container.containerId", target = "container")
    @Mapping(source = "activityType.activityName", target = "activityType")
    public abstract DocumentContainerActivityDto toDto(DocumentContainerActivity entity);

    // DTO → ENTITY
    @Mapping(target = "container", expression = "java(getContainerById(dto.getContainer()))")
    @Mapping(target = "activityType", expression = "java(getActivityTypeByName(dto.getActivityType()))")
    public abstract DocumentContainerActivity toEntity(DocumentContainerActivityDto dto);

    // LISTS
    public abstract List<DocumentContainerActivityDto> toDtoList(List<DocumentContainerActivity> entities);
    public abstract List<DocumentContainerActivity> toEntityList(List<DocumentContainerActivityDto> dtos);

    // HELPER METHODS
    protected DocumentContainer getContainerById(Long id) {
        return containerRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid container ID: " + id));
    }

    protected ActivityType getActivityTypeByName(String name) {
        return activityTypeRepo.findByActivityNameIgnoreCase(name)
                .orElseThrow(() -> new IllegalArgumentException("Invalid activity type: " + name));
    }
}
