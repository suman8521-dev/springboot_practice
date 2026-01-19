package com.example.demo.model.resp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.Map;

@Data
@AllArgsConstructor
@Builder
public class SourceResponse {
    private String id;
    private String sourceName;
    private String tenantId;
    private String sourceType;
    private String status;

    private Map<String, Object> config;

    private Instant createdAt;
    private Instant modifiedAt;
    private String createdBy;
    private String modifiedBy;



}
