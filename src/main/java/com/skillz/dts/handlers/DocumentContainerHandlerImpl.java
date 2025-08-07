package com.skillz.dts.handlers;

import com.skillz.dts.dtos.DocumentContainerDto;
import com.skillz.dts.entities.ContainerType;
import com.skillz.dts.entities.DocumentContainer;
import com.skillz.dts.mappers.DocumentContainerMapperImpl;
import com.skillz.dts.repositories.ContainerTypeRepo;
import com.skillz.dts.repositories.DocumentContainerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class DocumentContainerHandlerImpl implements IDocumentContainerHandler {

    private final DocumentContainerRepo documentContainerRepo;
    private final DocumentContainerMapperImpl mapper;
    private final ContainerTypeRepo containerTypeRepo;

    @Override
    public List<DocumentContainerDto> getAllContainers(){
        List<DocumentContainer> containers = documentContainerRepo.findAll();
        return mapper.toDtos(containers);
    }

    @Override
    public List<DocumentContainerDto> getAllContainersByType(String type) {
        return documentContainerRepo.findAll().stream()
                .filter(container -> container.getContainerType().getTypeName().equalsIgnoreCase(type))
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public DocumentContainerDto getContainerById(Long id){ // TODO remove this and add a custom query
        Optional<DocumentContainer> container = documentContainerRepo.findById(id);
        return container.map(mapper::toDto).orElse(null);
    }

    @Override
    public List<DocumentContainerDto> getContainersFromUser(String userId) { //TOOO remove this and add custom query
        return documentContainerRepo.findAll().stream()
                .filter(container -> container.getCreateUser().equalsIgnoreCase(userId))
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public DocumentContainerDto createNewContainer(DocumentContainerDto dto){

        ContainerType containerType = containerTypeRepo.findById(dto.getContainerType().getTypeName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Container type not found: " + dto.getContainerType().getTypeName()));

        DocumentContainer entity = mapper.toEntity(dto);

        entity.setContainerType(containerType);

        entity.setRecEffDate(LocalDateTime.now());
        entity.setCreateUser("admin");

        return mapper.toDto(documentContainerRepo.save(entity));
    }

    @Override
    public DocumentContainerDto deleteContainer(Long id){
        DocumentContainer container = documentContainerRepo.findById(id).orElse(null);

        if(container != null) {
            documentContainerRepo.delete(container);
        }

        return mapper.toDto(container);

    }

}
