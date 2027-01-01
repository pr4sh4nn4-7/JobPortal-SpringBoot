package com.prashanna.service_company.services.user.impl;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.transaction.Transactional;

import com.prashanna.service_company.dto.CompanySize;
import com.prashanna.service_company.dto.CompanyStatus;
import com.prashanna.service_company.dto.CompanyType;
import com.prashanna.service_company.dto.IndustryType;
import com.prashanna.service_company.dto.request.CompanyRequest;
import com.prashanna.service_company.dto.request.CursorRequest;
import com.prashanna.service_company.dto.response.CompanyMetaResponse;
import com.prashanna.service_company.dto.response.CompanyResponse;
import com.prashanna.service_company.dto.response.PaginationResponse;
import com.prashanna.service_company.entity.Company;
import com.prashanna.service_company.exception.AccessDeniedException;
import com.prashanna.service_company.exception.CompanyNotFound;
import com.prashanna.service_company.repository.CompanyRepo;
import com.prashanna.service_company.services.user.UserCompanyService;
import com.prashanna.service_company.utils.CompanyCreationUtils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserCompanyServiceImpl implements UserCompanyService {
    private final CompanyRepo companyRepo;
    private final CompanyCreationUtils companyCreationUtils;

    @Override
    public PaginationResponse getAllCompanies(CursorRequest cursorReq) {

        int size = cursorReq.getSize();

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }

        List<Company> companies;
        Pageable pageable = PageRequest.of(0, size + 1);
        if (cursorReq.getCreatedAt() == null || cursorReq.getId() == null) {
            companies = companyRepo.findFirstPage(pageable);

        } else {

            companies = companyRepo.findByNextPage(
                    cursorReq.getId(),
                    cursorReq.getCreatedAt(),
                    pageable);
        }

        boolean hasNext = companies.size() > size;

        if (hasNext) {
            companies.remove(companies.size() - 1);
        }

        String nextId = null;
        LocalDateTime nextCreated = null;

        if (hasNext) {
            Company last = companies.get(companies.size() - 1);
            nextId = last.getId();
            nextCreated = last.getCreatedAt();
        }

        List<CompanyResponse> content = companies.stream()
                .map(CompanyResponse::from)
                .toList();

        CursorRequest nextCursor = hasNext ? new CursorRequest(
                size, nextId, nextCreated) : null;

        return new PaginationResponse(
                content, nextCursor, size, hasNext);
    }

    @Override
    public List<CompanyResponse> getMyCompany(String ownerId) {

        return companyRepo.findAllByOwnerId(ownerId)
                .stream()
                .map(CompanyResponse::from)
                .toList();
    }

    @Override
    public CompanyResponse getCompanyById(String id) {
        return companyRepo.findById(id).map(CompanyResponse::from)
                .orElseThrow(() -> new CompanyNotFound("company not found"));
    }

    @Override
    @Transactional
    public CompanyResponse createCompany(String ownerId, CompanyRequest req) {

        String slug = companyCreationUtils.generateUniqueSlug(req.getName());
        if (companyRepo.existsByRegistrationNumberIgnoreCase(req.getRegistrationNumber().trim()) ||
                companyRepo.existsByName(req.getName().trim()) ||
                companyRepo.existsByWebsite(req.getWebsite().trim()) ||
                companyRepo.existsBySlug(req.getSlug() != null ? req.getSlug().trim()
                        : companyCreationUtils.generateUniqueSlug(req.getName().trim()))) {
            throw new IllegalArgumentException("Company with the same registration number already exists");

        }

        if (req.getSlug() != null) {
            slug = req.getSlug().trim();
        }

        Company company = Company.builder()
                .name(req.getName())
                .slug(slug)
                .tagline(req.getTagline())
                .description(req.getDescription())
                .logoUrl(req.getLogoUrl())
                .coverImageUrl(req.getCoverImageUrl())
                .companyStatus(CompanyStatus.ACTIVE)
                .companySize(req.getCompanySize())
                .companyType(req.getCompanyType())
                .website(req.getWebsite())
                .registrationNumber(req.getRegistrationNumber())
                .industryType(req.getIndustryType())
                .foundedYear(req.getFoundedYear())
                .ownerId(ownerId)
                .active(true)
                .build();
        Company savedCompany = companyRepo.save(company);
        CompanyResponse res = CompanyResponse.from(savedCompany);
        return res;

    }

    @Override
    public CompanyMetaResponse getCompanyMetaRespone() {
        CompanyMetaResponse response = CompanyMetaResponse.builder()
                .companyStatus(CompanyStatus.values())
                .companyTypes(CompanyType.values())
                .companySizes(CompanySize.values())
                .industryTypes(IndustryType.values())
                .build();
        return response;

    }

    @Override
    @Transactional
    public void deleteCompany(String ownerId, String companyId) {
        int deleteCount = companyRepo.deleteByIdAndOwnerId(companyId, ownerId);
        if (deleteCount == 0) {
            throw new AccessDeniedException("You are not authorized to delete this company or it does not exist");
        }

    }

    // @Override
    // public List<CompanyResponse> getCompanyByfilter(CompanyType companyType,
    // IndustryType industryType,
    // CompanySize companySize,
    // CompanyStatus companyStatus) {
    //
    // return null;
    // }

}
