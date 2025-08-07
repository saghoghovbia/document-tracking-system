package com.skillz.dts.repositories;

import com.skillz.dts.entities.ActivityType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ActivityTypeRepo extends JpaRepository <ActivityType, String> {

    Optional<ActivityType> findByActivityNameIgnoreCase(String name);

    List<ActivityType> findByActivityDescContainingIgnoreCase(String keyword); //TODO Look into this more. Maybe get rid of...maybe
}
