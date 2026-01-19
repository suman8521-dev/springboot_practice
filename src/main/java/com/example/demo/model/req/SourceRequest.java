package com.example.demo.model.req;

import com.example.demo.constant.SourceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class SourceRequest {

    @NotBlank(message = "sourceName is required")
    @Size(min = 3, max = 100, message = "sourceName must be between 3 and 100 characters")
    private String sourceName;

    private String tenantId;

    private SourceType sourceType;
    private Map<String, Object> config; // dynamic JSON
    private String createdBy;

    private List<String> resourceList;

    @Pattern(
            regexp = "MANUAL|SCHEDULED",
            message = "triggerType must be MANUAL or SCHEDULED"
    )
    @NotBlank(message = "triggerType is required")
    private String triggerType; // MANUAL | SCHEDULED

}
