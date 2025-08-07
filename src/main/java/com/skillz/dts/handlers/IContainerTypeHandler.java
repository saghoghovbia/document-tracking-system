package com.skillz.dts.handlers;

import com.skillz.dts.dtos.ContainerTypeDto;

import java.util.List;

public interface IContainerTypeHandler {

    List<ContainerTypeDto> getAllContainerTypes();

    ContainerTypeDto getContainerType(String type);

    ContainerTypeDto createNewContainerType(ContainerTypeDto dto);

    ContainerTypeDto removeContainerType(String type);



}
