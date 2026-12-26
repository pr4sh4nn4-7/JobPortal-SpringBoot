package com.prashanna.commonLib.dto.response;

import java.util.Map;

import lombok.Data;

@Data
public class ErrorResponse {
    private String error;
    private int status;
    private String message;
    private Map<String, Object> fieldError;
    private String path;

}
