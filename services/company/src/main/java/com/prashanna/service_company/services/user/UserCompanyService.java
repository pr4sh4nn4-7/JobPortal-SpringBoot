package com.prashanna.service_company.services.user;

import java.util.List;

import com.prashanna.service_company.dto.request.CompanyRequest;
import com.prashanna.service_company.dto.response.CompanyResponse;

import org.springframework.stereotype.Service;

@Service
public interface UserCompanyService {
    CompanyResponse createCompany(String ownerId, CompanyRequest req);

    CompanyResponse getCompanyById(String id);

    CompanyResponse getMyCompany(String ownerId);

    List<CompanyResponse> getAllCompanies();

}
