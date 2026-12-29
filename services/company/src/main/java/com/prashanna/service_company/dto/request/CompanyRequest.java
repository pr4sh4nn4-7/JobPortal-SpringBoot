package com.prashanna.service_company.dto.request;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.prashanna.service_company.dto.*;
import com.prashanna.service_company.dto.response.SocialLinkResponse;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyRequest {

    @NotBlank(message = "company name is required")
    private String name;

    private String slug;

    private String tagline;

    private String description;

    private String logoUrl;

    private String coverImageUrl;

    @Pattern(regexp = "^(https?://)?(www\\.)?([a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}(:[0-9]{1,5})?(/[^\\s]*)?$", message = "Invalid website URL")
    private String website;

    @Min(value = 1800, message = "Founded year must be at least 1800")
    @Max(value = 2026, message = "Founded year cannot be in the future")
    private Integer foundedYear;

    private CompanySize CompanySize;

    private CompanyType companyType;

    private IndustryType industryType;

    private CompanyStatus CompanyStatus;

    // private String registrationNumber;

    // private String ownerId;

    private List<SocialLinkResponse> socialLinks;

}
