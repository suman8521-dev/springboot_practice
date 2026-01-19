package com.example.demo.constant;

import lombok.Getter;

@Getter
public enum CustomMessage {

    SUCCESS("Operation succeeded.");

    private String message;

    private CustomMessage(String message) {
        this.message = message;
    }

}