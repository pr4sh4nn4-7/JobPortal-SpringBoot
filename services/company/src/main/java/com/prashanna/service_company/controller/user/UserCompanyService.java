package com.prashanna.service_company.controller.user;

import java.util.List;

import jakarta.validation.Valid;

import com.prashanna.service_company.dto.request.CursorRequest;
import com.prashanna.service_company.dto.response.CompanyResponse;
import com.prashanna.service_company.dto.response.PaginationResponse;
import com.prashanna.service_company.services.user.impl.UserCompanyServiceImpl;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/company/")
@RequiredArgsConstructor
public class UserCompanyService {
    private final UserCompanyServiceImpl userCompanyServiceImpl;

    @GetMapping("/all")
    public PaginationResponse getAllcompanies(
            @Valid @ModelAttribute CursorRequest cursor) {

        return userCompanyServiceImpl.getAllCompanies(cursor);
    }

    @GetMapping("/my")
    public List<CompanyResponse> getMyCompany(@AuthenticationPrincipal Jwt jwt) {
        String ownerId = jwt.getClaim("uid");
        return userCompanyServiceImpl.getMyCompany(ownerId);

    }

    @GetMapping("/{id}")
    public CompanyResponse getCompany(@PathVariable("id") String id) {
        return userCompanyServiceImpl.getCompanyById(id);

    }

}
