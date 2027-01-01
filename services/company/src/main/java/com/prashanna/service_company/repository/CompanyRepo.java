package com.prashanna.service_company.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.prashanna.service_company.dto.CompanySize;
import com.prashanna.service_company.dto.CompanyStatus;
import com.prashanna.service_company.dto.CompanyType;
import com.prashanna.service_company.dto.IndustryType;
import com.prashanna.service_company.entity.Company;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CompanyRepo extends JpaRepository<Company, String> {

    Optional<Company> findByIdAndCompanyStatus(String id, CompanyStatus status);

    @Query("""
            SELECT c FROM Company c
            ORDER BY c.createdAt DESC, c.id DESC
            """)
    List<Company> findFirstPage(Pageable pageable);

    @Query("""
                SELECT c FROM Company c
                WHERE (
                    :createdAt IS NULL
                    OR c.createdAt < :createdAt
                    OR (c.createdAt = :createdAt AND c.id < :id)
                )
                ORDER BY c.createdAt DESC, c.id DESC
            """)
    List<Company> findByNextPage(
            @Param("id") String id,
            @Param("createdAt") LocalDateTime createdAt,
            Pageable pageable);

    List<Company> findAllByOwnerId(String ownerId);

    Company findByOwnerId(String ownerId);

    boolean existsByOwnerId(String ownerId);

    boolean existsBySlug(String slug);

    boolean existsByFoundedYear(Integer foundedYear);

    boolean existsByWebsite(String website);

    boolean existsByName(String name);

    boolean existsByRegistrationNumberIgnoreCase(String registrationNumber);

    @Query("""
            SELECT c FROM Company c
            WHERE (:companyType IS NULL OR c.companyType = :companyType)
            AND (:industryType IS NULL OR c.industryType = :industryType)
            AND (:companySize IS NULL OR c.companySize = :companySize)
            AND (:companyStatus IS NULL OR c.companyStatus = :companyStatus)
            """)
    List<Company> findByFilters(
            @Param("companyType") CompanyType companyType,
            @Param("industryType") IndustryType industryType,
            @Param("companySize") CompanySize companySize,
            @Param("companyStatus") CompanyStatus companyStatus);

    int deleteByIdAndOwnerId(String id, String ownerId);
}
