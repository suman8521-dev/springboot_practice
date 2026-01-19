package com.example.demo.exception;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Data;
import java.time.Instant;


@Data
@Builder
@JsonPropertyOrder({ "success", "message", "data", "timestamp" })
public class ErrorResponse {
    private boolean success;
    private String message;
    private Object data;
    private Instant timestamp;
}
