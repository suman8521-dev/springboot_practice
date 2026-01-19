package com.example.demo.model.resp;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonPropertyOrder({ "success", "message", "data" })
public class ServiceResponse{

    public boolean success;
    public String message;
    public Object data;

}
