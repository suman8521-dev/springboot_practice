package com.example.demo.constant;


import com.example.demo.exception.ApplicationException;

public enum SourceType {
    POSTGRESQL, S3, DYNAMODB,MYSQL;

    public static SourceType fromString(String value) {
        try {
            return SourceType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException  e) {
            throw new ApplicationException("Unsupported sourceType: " + value);
        }
    }
}

