package com.prashanna.service_company.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

import com.prashanna.service_company.dto.CompanyType;
import com.prashanna.service_company.dto.IndustryType;
import com.prashanna.service_company.dto.CompanySize;

import com.prashanna.service_company.dto.CompanyStatus;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "companies", indexes = {
        @Index(name = "idx_company_owner_id", columnList = "owner_id"),
        @Index(name = "idx_company_industry_created", columnList = "industry_type, created_at"),
        @Index(name = "idx_company_created_with_id", columnList = "created_at , id")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(length = 255)
    private String tagline;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String logoUrl;

    private String coverImageUrl;

    @Column(nullable = false)
    private String website;
    @Column(nullable = false)
    private Integer foundedYear;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CompanySize companySize;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CompanyType companyType;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private IndustryType industryType;

    @Column(nullable = false)
    private CompanyStatus companyStatus;

    @Column(unique = true, nullable = false)
    private String registrationNumber;

    @Column(nullable = false)
    private String ownerId;

    @ElementCollection
    private List<SocialLink> socialLinks = new ArrayList<>();

    private Boolean active;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
