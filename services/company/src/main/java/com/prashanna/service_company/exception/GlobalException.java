package com.prashanna.service_company.exception;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import com.prashanna.commonLib.dto.response.ErrorResponse;
import com.prashanna.commonLib.dto.response.FieldValidationError;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.lang.reflect.Field;
import java.util.Arrays;

@RestControllerAdvice
public class GlobalException {

    private List<String> getEnumValues(Object target, String fieldName) {

        if (target == null) {
            return List.of();
        }

        Class<?> current = target.getClass();

        while (current != null) {
            try {
                Field field = current.getDeclaredField(fieldName);

                if (field.getType().isEnum()) {
                    return Arrays.stream(field.getType().getEnumConstants())
                            .map(value -> ((Enum<?>) value).name())
                            .toList();
                }

                return List.of();

            } catch (NoSuchFieldException ex) {
                current = current.getSuperclass();
            }
        }

        return List.of();
    }

    @ExceptionHandler({ CompanyNotFound.class })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse companyNotFoundHandler(CompanyNotFound ex, HttpServletRequest req) {
        ErrorResponse res = new ErrorResponse();
        res.setError("NOT FOUND");
        res.setMessage(ex.getMessage());
        res.setStatus(HttpStatus.NOT_FOUND.value());
        res.setFieldError(null);
        res.setPath(req.getRequestURI());
        return res;

    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse companyNotFoundHandler(UnauthorizedException ex, HttpServletRequest req) {
        ErrorResponse res = new ErrorResponse();
        res.setError("UNAUTHORIZED");
        res.setMessage(ex.getMessage());
        res.setStatus(HttpStatus.UNAUTHORIZED.value());
        res.setFieldError(null);
        res.setPath(req.getRequestURI());
        return res;

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Object target = ex.getBindingResult().getTarget();

        List<FieldValidationError> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new FieldValidationError(
                        error.getField(),
                        error.getDefaultMessage(),
                        getEnumValues(target, error.getField())))
                .toList();

        ErrorResponse response = new ErrorResponse();
        response.setError("VALIDATION_FAILED");
        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setMessage("Request validation failed");
        response.setFieldError(fieldErrors);
        response.setPath(request.getRequestURI());

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler({ AccessDeniedException.class })
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorResponse accessDeniedHandler(AccessDeniedException ex, HttpServletRequest req) {
        ErrorResponse res = new ErrorResponse();
        res.setError("ACCESS DENIED");
        res.setMessage(ex.getMessage());
        res.setStatus(HttpStatus.FORBIDDEN.value());
        res.setFieldError(null);
        res.setPath(req.getRequestURI());
        return res;

    }

    @ExceptionHandler({ IllegalArgumentException.class })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse illegalArgumentHander(IllegalArgumentException ex, HttpServletRequest req) {
        ErrorResponse res = new ErrorResponse();
        res.setError("BAD REQUEST");
        res.setMessage(ex.getMessage());
        res.setStatus(HttpStatus.BAD_REQUEST.value());
        res.setFieldError(null);
        res.setPath(req.getRequestURI());
        return res;

    }
}
