package com.prashanna.commonLib.config;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.prashanna.commonLib.dto.response.ErrorResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class RestAtuthenticationEntryHandler implements AuthenticationEntryPoint {
    private final ObjectMapper map = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException authException) throws IOException, ServletException {

        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setContentType(MediaType.APPLICATION_JSONL_VALUE);

        ErrorResponse err = new ErrorResponse();
        err.setStatus(HttpStatus.FORBIDDEN.value());
        err.setError(" 403 FORBIDDEN");
        err.setMessage("You are not allowed to access this resources.");
        err.setFieldError(null);
        err.setPath(request.getRequestURI());

        response.getWriter().write(map.writeValueAsString(err));
    }

}
