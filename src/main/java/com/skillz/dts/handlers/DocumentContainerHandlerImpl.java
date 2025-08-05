package com.skillz.dts.handlers;

import com.skillz.dts.dtos.DocumentContainerDto;
import com.skillz.dts.entities.DocumentContainer;
import com.skillz.dts.mappers.DocumentContainerMapperImpl;
import com.skillz.dts.repositories.DocumentContainerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class DocumentContainerHandlerImpl implements IDocumentContainerHandler {

    private final DocumentContainerRepo documentContainerRepo;
    private final DocumentContainerMapperImpl mapper;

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
        DocumentContainer entity = mapper.toEntity(dto);
        entity.setRecEffDate(LocalDateTime.now());

        String userId = "admin"; //TODO fix and get rid of this

        entity.setCreateUser(userId);

        return mapper.toDto(documentContainerRepo.save(entity));
    }

    @Override
    public DocumentContainerDto deleteContainer(Long id){
        DocumentContainerDto containerDto = getContainerById(id);
        if(containerDto != null){
            documentContainerRepo.delete(mapper.toEntity(containerDto));
        }
        return containerDto;
    }

}
