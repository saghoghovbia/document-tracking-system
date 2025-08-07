package com.skillz.dts.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@Entity
@Table(name = "ActivityType")
public class ActivityType {
    @Id
    @Column(name = "activity_name", nullable = false, unique = true)
    String activityName;

    @Column(name = "actiity_description")
    String activityDesc;

    @Column(name = "creation_date")
    LocalDateTime creationDate;

    @Column(name = "create_user_id")
    String createUserId;

    @Column(name = "update_user_id")
    String updateUser;

    @Column(name = "date_effective")
    LocalDateTime dateEffc;

    @Column(name = "date_expired")
    LocalDateTime dateExp;

    @PrePersist
    protected void onCreate() {
        this.creationDate = LocalDateTime.now();
//        this.dateUpdated = LocalDateTime.now(); TODO add an update variable later
    }

//    @PreUpdate
//    protected void onUpdate() {
//        this.dateUpdated = LocalDateTime.now(); TODO add an update variable later
//    }

}
