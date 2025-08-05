package com.skillz.dts.handlers;

import com.skillz.dts.dtos.DocumentContainerActivityDto;

import java.time.LocalDateTime;
import java.util.List;


public interface IDocumentContainerActivity {

    List<DocumentContainerActivityDto> getAllContainerActivities();

    DocumentContainerActivityDto getContainerActivityById(Long id);

    DocumentContainerActivityDto saveContainerActivity(DocumentContainerActivityDto dto);

    void deleteContainerActivity(Long id);

//TODO activate these as future features
//    List<DocumentContainerActivity> findContainerActivityByStatus(String status);
//
//    List<DocumentContainerActivity> findContainerActivityByTimestamp(LocalDateTime time);
//
//    List<DocumentContainerActivity> findContainerActivityByUser(String user);

}
