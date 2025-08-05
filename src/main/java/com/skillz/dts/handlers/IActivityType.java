package com.skillz.dts.handlers;

import com.skillz.dts.dtos.ActivityTypeDto;

import java.util.List;
import java.util.Optional;

public interface IActivityType {

     List<ActivityTypeDto> getAllActivityTypes();

     Optional<ActivityTypeDto> getActivityTypeByName(String typeName);

     String getDescriptionByActivityName(String activityName);

     ActivityTypeDto createNewActivityType(ActivityTypeDto dto);

     ActivityTypeDto removeActivityType(String name);



}
