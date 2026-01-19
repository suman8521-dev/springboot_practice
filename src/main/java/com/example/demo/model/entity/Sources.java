package com.example.demo.model.entity;

import com.example.demo.constant.SourceType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "sources_tables")
@Data
public class Sources {

    @Id
    @Column(name = "id", nullable = false)
    private String id;

    @Column(name = "source_name", nullable = false)
    private String sourceName;


    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_type", nullable = false)
    private SourceType sourceType;

    /** ACTIVE | DELETED | PAUSED */
    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "config", nullable = false, columnDefinition = "text")
    private String config;

    @Column(name = "created_at", nullable = false)
    private String createdAt;

    @Column(name = "modified_at", nullable = false)
    private String modifiedAt;

    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @Column(name = "modified_by", nullable = false)
    private String modifiedBy;

    @Column(name = "meta", columnDefinition = "text")
    private String meta;

}
