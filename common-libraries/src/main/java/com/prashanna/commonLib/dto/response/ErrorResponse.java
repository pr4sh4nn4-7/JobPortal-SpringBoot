package com.prashanna.commonLib.dto.response;

import java.util.List;

import lombok.Data;

@Data
public class ErrorResponse {
    private String error;
    private int status;
    private String message;
    private List<FieldValidationError> fieldError;
    private String path;

}
