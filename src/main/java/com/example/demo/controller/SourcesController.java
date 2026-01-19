package com.example.demo.controller;

import com.example.demo.constant.CustomMessage;
import com.example.demo.model.req.SourceRequest;
import com.example.demo.model.resp.PageResponse;
import com.example.demo.model.resp.ServiceResponse;
import com.example.demo.model.resp.SourceResponse;
import com.example.demo.services.SourcesService;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/api/v1/source")
@Slf4j
public class SourcesController {

    @Autowired
    private SourcesService sourceService;

    @PostMapping
    public ResponseEntity<ServiceResponse> saveSource(@Valid @RequestBody SourceRequest request) throws JsonProcessingException {
        log.info("[POST] /api/v1/sources - Saving source | Payload: {}", request);
        ServiceResponse response = sourceService.saveSourceAndScan(request);
        log.info("Source and scan saved successfully | Response: {}", response);
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{sourceId}")
    public ResponseEntity<ServiceResponse> updateSourceAndScan(
            @PathVariable String sourceId,
            @RequestBody SourceRequest request) throws JsonProcessingException {
        log.info("[PUT] /api/sources/{} - Updating source | Payload: {}", sourceId, request);
        ServiceResponse response = sourceService.updateSourceAndScan(sourceId, request);
        log.info("Source and scan updated successfully | Response: {}", response);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{sourceId}")
    public ServiceResponse getSourceDetails(@PathVariable String sourceId) throws JsonProcessingException {
        log.info("[GET] /api/sources/{}/details - Fetching source details", sourceId);
        Map<String, Object> response = sourceService.getSourceDetails(sourceId);
        log.info("Source details retrieved successfully for id={} | Response Keys: {}", sourceId, response.keySet());
        return ServiceResponse.builder()
                .success(true)
                .message(CustomMessage.SUCCESS.getMessage())
                .data(response)
                .build();
    }

    @GetMapping
    public ResponseEntity<PageResponse<SourceResponse>> getSources(
            @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        return ResponseEntity.ok(
                sourceService.getSourcesWithPagination(pageNo, pageSize, sortBy, sortDir));
    }

    @DeleteMapping("/hard/{sourceId}")
    public ResponseEntity<ServiceResponse> hardDeleteSource(@PathVariable String sourceId) {
        return ResponseEntity.ok(sourceService.deleteSource(sourceId));
    }


}





