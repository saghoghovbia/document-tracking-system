package com.skillz.dts.handlers;

import com.skillz.dts.dtos.ActivityTypeDto;
import com.skillz.dts.entities.ActivityType;
import com.skillz.dts.mappers.ActivityTypeMapperImpl;
import com.skillz.dts.repositories.ActivityTypeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ActivityTypeHandlerImpl implements IActivityType {

    private final ActivityTypeRepo activityTypeRepo;
    private final ActivityTypeMapperImpl activityTypeMapper;


    public List<ActivityTypeDto> getAllActivityTypes(){
        return activityTypeMapper.toDtos(activityTypeRepo.findAll());
    }

    @Override
    public Optional<ActivityTypeDto> getActivityTypeByName(String activityName) {
        return activityTypeRepo.findByActivityName(activityName)
                .map(activityTypeMapper::toDto);  // Assuming your mapper has toDto(ActivityType)
    }

    @Override
    public String getDescriptionByActivityName(String activityName) {
        return activityTypeRepo.findByActivityName(activityName)
                .map(ActivityType::getActivityDesc)
                .orElse("Description not found");
    }

    @Override
    public ActivityTypeDto createNewActivityType(ActivityTypeDto dto){
        ActivityType typeEntity = activityTypeRepo.save(activityTypeMapper.toEntity(dto));
        return activityTypeMapper.toDto(typeEntity);
    }

    @Override
    public ActivityTypeDto removeActivityType(String name){
        Optional<ActivityTypeDto> optionalActivityType = getActivityTypeByName(name);
        optionalActivityType.ifPresent(activityTypeDto -> activityTypeRepo.delete(activityTypeMapper.toEntity(activityTypeDto)));
        return optionalActivityType.orElse(null);
    }
}
