package com.prashanna.commonLib.dto.response;

import java.util.List;

public record FieldValidationError(
        String field,
        String message,
        List<String> allowedValues) {
}
