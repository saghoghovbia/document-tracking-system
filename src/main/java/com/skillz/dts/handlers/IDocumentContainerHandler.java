package com.skillz.dts.handlers;

import com.skillz.dts.dtos.DocumentContainerDto;

import java.util.List;

public interface IDocumentContainerHandler {

     List<DocumentContainerDto> getAllContainers();

     List<DocumentContainerDto> getAllContainersByType(String type);

     DocumentContainerDto getContainerById(Long id);

     List<DocumentContainerDto> getContainersFromUser(String userId);

     DocumentContainerDto createNewContainer(DocumentContainerDto dto);

     DocumentContainerDto deleteContainer(Long id);

     //TODO Will likely want to look at all the children/parents of a container in a search
}
