package com.skillz.dts.handlers;

import com.skillz.dts.dtos.ContainerTypeDto;
import com.skillz.dts.entities.ContainerType;
import com.skillz.dts.mappers.ContainerTypeMapper;
import com.skillz.dts.repositories.ContainerTypeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ContainerTypeHandlerImpl implements IContainerTypeHandler  {

    private final ContainerTypeRepo containerTypeRepo;
    private final ContainerTypeMapper containerTypeMapper;

    @Override
    public List<ContainerTypeDto> getAllContainerTypes() {
        return containerTypeRepo.findAll().stream()
                .map(containerTypeMapper::toDto)
                .toList();
    }

    @Override
    public ContainerTypeDto getContainerType(String type){
        return containerTypeRepo.findById(type)
                .map(containerTypeMapper :: toDto)
                .orElse(null);
    }

    @Override
    public ContainerTypeDto createNewContainerType(ContainerTypeDto dto) {
        dto.setCreateUserId("admin"); //TODO change this logic to getting it through security context
        ContainerType saved = containerTypeRepo.save(containerTypeMapper.toEntity(dto));
        return containerTypeMapper.toDto(saved);
    }

    @Override
    public ContainerTypeDto removeContainerType(String type) {
        ContainerType containerType = containerTypeRepo.findById(type)
                .orElseThrow(() -> new RuntimeException("Container type not found"));
        containerTypeRepo.delete(containerType);
        return containerTypeMapper.toDto(containerType);
    }
}
