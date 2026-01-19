package com.example.demo.utils;

import com.example.demo.model.entity.Sources;
import com.example.demo.model.resp.SourceResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class ModelMapper {

    private final ObjectMapper mapper;

    public ModelMapper(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public SourceResponse toDto(Sources source) {

        Map<String, Object> configMap = new HashMap<>();

        try {
            configMap = mapper.readValue(
                    source.getConfig(),
                    new TypeReference<Map<String, Object>>() {}
            );
            configMap.remove("password");
        } catch (Exception ignored) {}

        return SourceResponse.builder()
                .id(source.getId())
                .sourceName(source.getSourceName())
                .tenantId(source.getTenantId())
                .sourceType(source.getSourceType().name())
                .status(source.getStatus())
                .config(configMap)
                .createdAt(Instant.parse(source.getCreatedAt()))
                .modifiedAt(Instant.parse(source.getModifiedAt()))
                .createdBy(source.getCreatedBy())
                .modifiedBy(source.getModifiedBy())
                .build();
    }

}
