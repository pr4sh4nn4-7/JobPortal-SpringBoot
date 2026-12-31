package com.prashanna.service_company.services.user;

import java.util.List;

import com.prashanna.service_company.dto.request.CursorRequest;
import com.prashanna.service_company.dto.response.CompanyResponse;
import com.prashanna.service_company.dto.response.PaginationResponse;

import org.springframework.stereotype.Service;

@Service
public interface UserCompanyService {
    // CompanyResponse createCompany(String ownerId, CompanyRequest req);
    CompanyResponse getCompanyById(String id);

    //
    List<CompanyResponse> getMyCompany(String ownerId);

    PaginationResponse getAllCompanies(CursorRequest req);

}
