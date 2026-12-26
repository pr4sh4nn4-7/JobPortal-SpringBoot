package com.prashanna.jobportal.user.exception;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

import com.prashanna.commonLib.dto.response.ErrorResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import tools.jackson.databind.exc.InvalidFormatException;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler({ UserNotFoundException.class })
    public ResponseEntity<ErrorResponse> userNotFoundHandler(UserNotFoundException ex, HttpServletRequest request) {

        ErrorResponse res = new ErrorResponse();
        res.setStatus(HttpStatus.NOT_FOUND.value());
        res.setError("Not Found");
        res.setMessage(ex.getMessage());
        res.setFieldError(null);
        res.setPath(request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);

    }

    @ExceptionHandler({ IllegalArgumentException.class })
    public ResponseEntity<ErrorResponse> illegalArgumentHandler(IllegalArgumentException ex,
            HttpServletRequest request) {

        ErrorResponse res = new ErrorResponse();
        res.setStatus(HttpStatus.BAD_REQUEST.value());
        res.setError("BAD_REQUEST");
        res.setMessage(ex.getMessage());
        res.setFieldError(null);
        res.setPath(request.getRequestURI());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> unreadableBodyHandler(HttpMessageNotReadableException ex,
            HttpServletRequest request) {

        String message = "Request body is missing or is not valid JSON";

        if (ex.getCause() instanceof InvalidFormatException cause
                && cause.getTargetType().isEnum()
                && !cause.getPath().isEmpty()) {
            String field = cause.getPath().get(cause.getPath().size() - 1).getPropertyName();
            message = field + " must be one of " + Arrays.toString(cause.getTargetType().getEnumConstants());
        }

        ErrorResponse res = new ErrorResponse();
        res.setStatus(HttpStatus.BAD_REQUEST.value());
        res.setError("BAD_REQUEST");
        res.setMessage(message);
        res.setFieldError(null);
        res.setPath(request.getRequestURI());

        return ResponseEntity.badRequest().body(res);
    }

    @ExceptionHandler({ UserAlreadyExistException.class })
    public ResponseEntity<ErrorResponse> userNotFoundHandler(UserAlreadyExistException ex, HttpServletRequest request) {

        ErrorResponse res = new ErrorResponse();
        res.setStatus(HttpStatus.BAD_REQUEST.value());
        res.setError("BAD REQUEST");
        res.setMessage(ex.getMessage());
        res.setFieldError(null);
        res.setPath(request.getRequestURI());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);

    }

    @ExceptionHandler({ BadCredentialsException.class })
    public ResponseEntity<ErrorResponse> badCredentialHandler(BadCredentialsException ex, HttpServletRequest request) {

        ErrorResponse res = new ErrorResponse();
        res.setStatus(HttpStatus.BAD_REQUEST.value());
        res.setError("BAD REQUEST");
        res.setMessage(ex.getMessage());
        res.setFieldError(null);
        res.setPath(request.getRequestURI());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);

    }
}
