package com.prashanna.service_company.utils;

import java.util.List;
import java.util.Locale;

import com.prashanna.service_company.repository.CompanyRepo;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CompanyCreationUtils {
    private final CompanyRepo companyRepo;

    public String generateUniqueSlug(String name) {

        String baseSlug = name.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");

        String slug = baseSlug;

        int counter = 1;

        while (companyRepo.existsBySlug(slug)) {
            slug = baseSlug + "-" + counter++;
        }

        return slug;
    }

}
