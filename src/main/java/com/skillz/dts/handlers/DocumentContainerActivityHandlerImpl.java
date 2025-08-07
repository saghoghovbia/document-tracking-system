package com.skillz.dts.handlers;

import com.skillz.dts.dtos.DocumentContainerActivityDto;
import com.skillz.dts.entities.ActivityType;
import com.skillz.dts.entities.DocumentContainer;
import com.skillz.dts.entities.DocumentContainerActivity;
import com.skillz.dts.exceptions.ResourceNotFoundException;
import com.skillz.dts.mappers.DocumentContainerActivityMapper;
import com.skillz.dts.repositories.ActivityTypeRepo;
import com.skillz.dts.repositories.DocumentContainerActivityRepo;
import com.skillz.dts.repositories.DocumentContainerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
@Service
public class DocumentContainerActivityHandlerImpl implements IDocumentContainerActivity{

    private final DocumentContainerActivityMapper containerActivityMapper;

    private final DocumentContainerActivityRepo containerActivityRepo;

    private final ActivityTypeRepo activityTypeRepo;

    private final DocumentContainerRepo documentContainerRepo;


    @Override
    public List<DocumentContainerActivityDto> getAllContainerActivities(){
        return containerActivityMapper.toDtoList(containerActivityRepo.findAll());
    }

    @Override
    public DocumentContainerActivityDto getContainerActivityById(Long id) {
        DocumentContainerActivity entity = containerActivityRepo.findById(id).orElse(null);
        return containerActivityMapper.toDto(entity);
    }


    @Override
    public DocumentContainerActivityDto saveContainerActivity(DocumentContainerActivityDto dto){
        ActivityType activityType = activityTypeRepo.findByActivityNameIgnoreCase(dto.getActivityType())
                .orElseThrow(() -> new ResourceNotFoundException("Activity Type " + dto.getActivityType() + " not found"));

        DocumentContainer documentContainer = documentContainerRepo.findById(dto.getContainer())
                .orElseThrow(() -> new ResourceNotFoundException("Document container not found"));

        DocumentContainerActivity containerActivity = containerActivityMapper.toEntity(dto);

        containerActivity.setActivityType(activityType);
        containerActivity.setContainer(documentContainer);

        DocumentContainerActivity saved = containerActivityRepo.save(containerActivity);
        return containerActivityMapper.toDto(saved);
    }

    @Override
    public void deleteContainerActivity(Long id){
        DocumentContainerActivity entity = containerActivityRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Activity not found with ID: " + id));
        containerActivityRepo.delete(entity);
    }
}
