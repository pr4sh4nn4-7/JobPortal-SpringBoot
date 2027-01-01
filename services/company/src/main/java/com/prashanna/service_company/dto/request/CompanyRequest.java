package com.prashanna.service_company.dto.request;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    private String tagline;

    private String description;

    private String logoUrl;

    private String slug;

    private String coverImageUrl;

    @Pattern(regexp = "^(https?://)?(www\\.)?([a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}(:[0-9]{1,5})?(/[^\\s]*)?$", message = "Invalid website URL")
    private String website;

    @Min(value = 1800, message = "Founded year must be at least 1800")
    @Max(value = 2026, message = "Founded year cannot be in the future")
    @NotNull(message = "Founded year is required")
    private Integer foundedYear;

    @NotNull(message = "Company size is required")

    private CompanySize companySize;

    @NotNull(message = "Company type is required")
    private CompanyType companyType;
    @NotNull(message = "Industry type is required")
    private IndustryType industryType;

    @NotBlank(message = "Registration number is required")
    private String registrationNumber;

    private List<SocialLinkResponse> socialLinks;

}
