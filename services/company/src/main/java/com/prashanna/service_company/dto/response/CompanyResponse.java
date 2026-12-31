package com.prashanna.service_company.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.prashanna.service_company.dto.CompanyType;
import com.prashanna.service_company.dto.IndustryType;
import com.prashanna.service_company.entity.Company;
import com.prashanna.service_company.entity.SocialLink;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.prashanna.service_company.dto.CompanySize;
import com.prashanna.service_company.dto.CompanyStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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

    private CompanyStatus companyStatus;

    private String registrationNumber;

    private String ownerId;

    private List<SocialLink> socialLinks;

    private Boolean active = true;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public static CompanyResponse from(Company company) {
        return CompanyResponse.builder()
                .id(company.getId())
                .name(company.getName())
                .slug(company.getSlug())
                .tagline(company.getTagline())
                .description(company.getDescription())
                .logoUrl(company.getLogoUrl())
                .coverImageUrl(company.getCoverImageUrl())
                .website(company.getWebsite())
                .foundedYear(company.getFoundedYear())
                .CompanySize(company.getCompanySize())
                .companyType(company.getCompanyType())
                .industryType(company.getIndustryType())
                .companyStatus(company.getCompanyStatus())
                .registrationNumber(company.getRegistrationNumber())
                .ownerId(company.getOwnerId())
                .socialLinks(company.getSocialLinks())
                .active(company.getActive())
                .createdAt(company.getCreatedAt())
                .build();

    }

}
