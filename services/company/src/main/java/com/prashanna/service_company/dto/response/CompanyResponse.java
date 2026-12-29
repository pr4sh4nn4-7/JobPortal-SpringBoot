package com.prashanna.service_company.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.prashanna.service_company.dto.CompanyType;
import com.prashanna.service_company.dto.IndustryType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.prashanna.service_company.dto.CompanySize;
import com.prashanna.service_company.dto.CompanyStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyResponse {
    private String id;

    private String name;

    private String slug;

    private String tagline;

    private String description;

    private String logoUrl;

    private String coverImageUrl;

    private String website;

    private Integer foundedYear;

    private CompanySize CompanySize;

    private CompanyType companyType;

    private IndustryType industryType;

    private CompanyStatus CompanyStatus;

    private String registrationNumber;

    private String ownerId;

    private List<SocialLinkResponse> socialLinks;

    private Boolean active = true;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
