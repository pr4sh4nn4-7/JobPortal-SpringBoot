package com.prashanna.service_company.dto.response;

import com.prashanna.service_company.dto.CompanySize;
import com.prashanna.service_company.dto.CompanyStatus;
import com.prashanna.service_company.dto.CompanyType;
import com.prashanna.service_company.dto.IndustryType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CompanyMetaResponse {
    private CompanyStatus[] companyStatus;
    private CompanyType[] companyTypes;
    private CompanySize[] companySizes;
    private IndustryType[] industryTypes;

}
