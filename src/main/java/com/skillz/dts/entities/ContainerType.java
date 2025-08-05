package com.skillz.dts.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@Entity
@Table(name = "container_type")
public class ContainerType {

    @Id
    @Column(name = "type_name") //might have to switch to typeName
    private String typeName;

    @Column(name = "type_description")
    private String typeDescription;

    @Column(name = "creation_date")
    private LocalDateTime creationDate;

    @Column(name = "create_user_id")
    private String createUserId;

    @Column(name = "update_user_id")
    private String updateUserId;

    @Column(name = "date_effective")
    private LocalDateTime dateEffective;

    @Column(name = "date_expired")
    private LocalDateTime dateExpired;

}
