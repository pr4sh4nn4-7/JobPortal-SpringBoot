package com.prashanna.service_company.exception;

import jakarta.servlet.http.HttpServletRequest;

import com.prashanna.commonLib.dto.response.ErrorResponse;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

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

}
