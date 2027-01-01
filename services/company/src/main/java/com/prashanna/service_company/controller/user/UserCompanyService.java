package com.prashanna.service_company.controller.user;

import java.util.List;

import jakarta.validation.Valid;

import com.prashanna.service_company.dto.request.CompanyRequest;
import com.prashanna.service_company.dto.request.CursorRequest;
import com.prashanna.service_company.dto.response.CompanyMetaResponse;
import com.prashanna.service_company.dto.response.CompanyResponse;
import com.prashanna.service_company.dto.response.PaginationResponse;
import com.prashanna.service_company.exception.UnauthorizedException;
import com.prashanna.service_company.services.user.impl.UserCompanyServiceImpl;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/company/user")
@RequiredArgsConstructor
public class UserCompanyService {
    private final UserCompanyServiceImpl userCompanyServiceImpl;

    @PostMapping("/create")
    @ResponseStatus(code = HttpStatus.CREATED)
    public CompanyResponse createCompany(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody CompanyRequest req) {
        if (jwt == null || jwt.getClaim("uid") == null) {
            throw new UnauthorizedException("User is not authenticated");

        }
        String ownerId = jwt.getClaim("uid");
        return userCompanyServiceImpl.createCompany(ownerId, req);

    }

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

    @GetMapping("/metadata")
    public CompanyMetaResponse getCompanyMetaResponse() {
        return userCompanyServiceImpl.getCompanyMetaRespone();
    }

    @DeleteMapping("/{companyId}")
    public void deleteCompany(@AuthenticationPrincipal Jwt jwt, @PathVariable("companyId") String companyId) {
        if (jwt == null || jwt.getClaim("uid") == null) {
            throw new UnauthorizedException("User is not authenticated");
        }
        String ownerId = jwt.getClaim("uid");
        userCompanyServiceImpl.deleteCompany(ownerId, companyId);
    }

}
