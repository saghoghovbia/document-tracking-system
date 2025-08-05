package com.skillz.dts.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "document_container_activity")
public class DocumentContainerActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "activity_seq")
    @SequenceGenerator(name = "activity_seq", sequenceName = "activity_seq", allocationSize = 1)
    @Column(name = "activity_id")
    private Long activityId;

    @ManyToOne()
    @JoinColumn(name = "container_id", referencedColumnName = "container_id", nullable = false)
    private DocumentContainer container;

    @ManyToOne
    @JoinColumn(name = "activity_type", referencedColumnName = "activity_name", nullable = false)
    private ActivityType activityType;


    @Column(name = "activity_timestamp")
    private LocalDateTime activityTS;

    @Column(name = "status")
    private String status;

    @Column(name = "create_user")
    private String createUser;

    @Column(name = "update_user")
    private String updateUser;

    @Column(name = "create_date")
    private LocalDateTime createDate;

    @Column(name = "update_date")
    private LocalDateTime updateDate;

    @Column(name = "metadata")
    private String metadata;

}
