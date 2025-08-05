package com.skillz.dts.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Data
@Entity
@Table(name = "document_container")
public class DocumentContainer {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "document_container_seq")
    @SequenceGenerator(name = "document_container_seq", sequenceName = "document_container_seq", allocationSize = 1)
    @Column(name = "container_id")
    private Long containerId;

    @ManyToOne
    @JoinColumn(name = "container_type", referencedColumnName = "type_name")
    private ContainerType containerType;

    //@JsonIgnore
    @ManyToOne
    @JoinColumn(name = "parent_id", referencedColumnName = "container_id")
    private DocumentContainer parent;

    @Column(name = "create_user_id")
    private String createUser;

    @Column(name = "rec_eff_date")
    private LocalDateTime recEffDate;

    @Column(name = "rec_exp_date")
    private LocalDateTime recExpDate;

    @PrePersist
    public void prePersist(){
        this.recEffDate = LocalDateTime.now();
    }


}
