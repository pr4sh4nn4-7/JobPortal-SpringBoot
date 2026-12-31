package com.prashanna.service_company.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.prashanna.service_company.dto.CompanyStatus;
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

}
