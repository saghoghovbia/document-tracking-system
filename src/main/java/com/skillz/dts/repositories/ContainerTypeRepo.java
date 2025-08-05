package com.skillz.dts.repositories;

import com.skillz.dts.entities.ActivityType;
import com.skillz.dts.entities.ContainerType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContainerTypeRepo extends JpaRepository<ContainerType, String> {

    Optional<ActivityType> findByTypeName(String name);

    List<ActivityType> findByTypeDescriptionContainingIgnoreCase(String keyword); //TODO Look into this more. Maybe get rid of...maybe


}
