package com.prashanna.service_company.controller.user;

import jakarta.validation.Valid;

import com.prashanna.service_company.dto.request.CursorRequest;
import com.prashanna.service_company.dto.response.PaginationResponse;
import com.prashanna.service_company.services.user.impl.UserCompanyServiceImpl;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/company/user")
@RequiredArgsConstructor
public class UserCompanyService {
    private final UserCompanyServiceImpl userCompanyServiceImpl;

    @GetMapping
    public PaginationResponse getAllcompanies(
            @Valid @ModelAttribute CursorRequest cursor) {

        return userCompanyServiceImpl.getAllCompanies(cursor);
    }

}
