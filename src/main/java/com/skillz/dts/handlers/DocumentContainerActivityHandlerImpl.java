package com.skillz.dts.handlers;

import com.skillz.dts.dtos.DocumentContainerActivityDto;
import com.skillz.dts.entities.DocumentContainerActivity;
import com.skillz.dts.mappers.DocumentContainerActivityMapper;
import com.skillz.dts.repositories.DocumentContainerActivityRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
@Service
public class DocumentContainerActivityHandlerImpl implements IDocumentContainerActivity{

    private final DocumentContainerActivityMapper containerActivityMapper;

    private final DocumentContainerActivityRepo containerActivityRepo;


    @Override
    public List<DocumentContainerActivityDto> getAllContainerActivities(){
        return containerActivityMapper.toDtoList(containerActivityRepo.findAll());
    }

    @Override
    public DocumentContainerActivityDto getContainerActivityById(Long id) {
        DocumentContainerActivity entity = containerActivityRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Activity not found with ID: " + id));
        return containerActivityMapper.toDto(entity);
    }


    @Override
    public DocumentContainerActivityDto saveContainerActivity(DocumentContainerActivityDto dto){
        DocumentContainerActivity saved = containerActivityRepo.save(containerActivityMapper.toEntity(dto));
        return containerActivityMapper.toDto(saved);
    }

    @Override
    public void deleteContainerActivity(Long id){
        DocumentContainerActivity entity = containerActivityRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Activity not found with ID: " + id));
        containerActivityRepo.delete(entity);
    }
}
