package com.example.demo.services;

import com.example.demo.constant.CustomMessage;
import com.example.demo.exception.ApplicationException;
import com.example.demo.model.entity.Sources;
import com.example.demo.model.req.SourceRequest;
import com.example.demo.model.resp.PageResponse;
import com.example.demo.model.resp.ServiceResponse;
import com.example.demo.model.resp.SourceResponse;
import com.example.demo.repo.SourcesRepository;
import com.example.demo.utils.ModelMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class SourcesService {

    @Autowired
    private SourcesRepository repo;
    private final ModelMapper mapper;
    private final UUIDGeneratorService uuidGeneratorService;

    public SourcesService(ModelMapper mapper, UUIDGeneratorService uuidGeneratorService) {
        this.mapper = mapper;
        this.uuidGeneratorService = uuidGeneratorService;
    }


    public ServiceResponse updateSourceAndScan(String sourceId, SourceRequest request) throws JsonProcessingException {
        log.info("Updating source and adding scan for sourceId: {}", sourceId);

        Sources source =getSourceById(sourceId);

        source.setSourceName(request.getSourceName());
        source.setTenantId(request.getTenantId());
        source.setSourceType(request.getSourceType());

        source.setStatus("ACTIVE");

        Map<String, Object> config = request.getConfig();
        source.setConfig(new ObjectMapper().writeValueAsString(config));

        source.setModifiedAt(Instant.now().toString());
        source.setModifiedBy(request.getCreatedBy());
        source.setMeta(
                new ObjectMapper().writeValueAsString(request.getResourceList())
        );

        Sources updatedSource = repo.save(source);

        SourceResponse dto = mapper.toDto(updatedSource);

        log.info("Source updated successfully for ID: {}", sourceId);
        return ServiceResponse.builder()
                .success(true)
                .message(CustomMessage.SUCCESS.getMessage())
                .data(dto)
                .build();
    }

        public ServiceResponse saveSourceAndScan(SourceRequest request) throws JsonProcessingException {
        log.info("Saving new source | Payload: {}", request);
        String sourcecode = uuidGeneratorService.getUUID();
        Sources source = new Sources();
        source.setId(sourcecode);
        source.setSourceName(request.getSourceName());
        source.setTenantId(request.getTenantId());
        source.setSourceType(request.getSourceType());

        source.setStatus("ACTIVE");

        Map<String, Object> config = request.getConfig();
        source.setConfig(new ObjectMapper().writeValueAsString(config));

        source.setCreatedAt(Instant.now().toString());
        source.setModifiedAt(Instant.now().toString());
        source.setCreatedBy(request.getCreatedBy());
        source.setModifiedBy(request.getCreatedBy());
        source.setMeta(
                    new ObjectMapper().writeValueAsString(request.getResourceList())
            );


            Sources saved=repo.save(source);
        SourceResponse dto = mapper.toDto(saved);
        return ServiceResponse.builder()
                .success(true)
                .message(CustomMessage.SUCCESS.getMessage())
                .data(dto)
                .build();
    }


    public Map<String, Object> getSourceDetails(String sourceId) throws JsonProcessingException {

        log.info("Fetching details for source ID: {}", sourceId);
        Sources source = getSourceById(sourceId);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", source.getId());
        response.put("sourceName", source.getSourceName());
        response.put("tenantId", source.getTenantId());
        response.put("sourceType", source.getSourceType());
        response.put("status", source.getStatus());
        response.put("createdBy", source.getCreatedBy());
        response.put("createdAt", source.getCreatedAt());
        response.put("modifiedBy", source.getModifiedBy());
        response.put("modifiedAt", source.getModifiedAt());

        if (source.getConfig() != null) {
            response.put("config", new ObjectMapper().readValue(source.getConfig(), Map.class));
        }
        log.info("Source details fetched for ID: {}", sourceId);
        return response;
    }


    public Sources getSourceById(String sourceId) {
        return repo.findById(sourceId)
                .orElseThrow(() -> new ApplicationException("Source not found with id " + sourceId));
    }

    public PageResponse<SourceResponse> getSourcesWithPagination(
            int pageNo,
            int pageSize,
            String sortBy,
            String sortDir) {

        if (pageNo < 0 || pageSize <= 0) {
            throw new ApplicationException(
                    "Page number must be >= 0 and page size must be > 0"
            );
        }

        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Sources> page = repo.findAll(pageable);

        List<SourceResponse> dtoList = page.getContent()
                .stream()
                .map(mapper::toDto)
                .toList();

        return PageResponse.<SourceResponse>builder()
                .data(dtoList)
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .pageNo(page.getNumber())
                .pageSize(page.getSize())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .build();
    }

    public ServiceResponse deleteSource(String sourceId) {
        log.info("Deleting source with ID: {}", sourceId);

        Sources source = getSourceById(sourceId);
        repo.delete(source);
        log.info("Source permanently deleted: {}", sourceId);
        return ServiceResponse.builder()
                .success(true)
                .message("Source permanently deleted.")
                .data(null)
                .build();
    }


}
