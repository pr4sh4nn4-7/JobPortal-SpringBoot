package com.prashanna.service_company.repository;

import java.util.Optional;

import com.prashanna.service_company.dto.CompanyStatus;
import com.prashanna.service_company.entity.Company;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepo extends JpaRepository<Company, String> {

    Optional<Company> findByIdAndCompanyStatus(String id, CompanyStatus status);

}
