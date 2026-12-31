package com.prashanna.service_company.services.user.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import com.prashanna.service_company.dto.request.CursorRequest;
import com.prashanna.service_company.dto.response.CompanyResponse;
import com.prashanna.service_company.dto.response.PaginationResponse;
import com.prashanna.service_company.entity.Company;
import com.prashanna.service_company.exception.CompanyNotFound;
import com.prashanna.service_company.repository.CompanyRepo;
import com.prashanna.service_company.services.user.UserCompanyService;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserCompanyServiceImpl implements UserCompanyService {
    private final CompanyRepo companyRepo;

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

}
