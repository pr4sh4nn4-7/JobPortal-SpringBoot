package com.prashanna.service_company.dto;

public enum CompanySize {
    SMALL_11_50("11-50"),
    MEDIUM_51_200("51-200"),
    MEDIUM_201_500("201-500"),
    LARGE_501_1000("501-1000"),
    ENTERPRISE_1001_PLUS("1001+");

    private final String label;

    CompanySize(String label) {
        this.label = label;

    }

    public String getLabel() {
        return label;
    }

}
