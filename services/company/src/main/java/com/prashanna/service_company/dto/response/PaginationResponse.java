package com.prashanna.service_company.dto.response;

import java.util.List;

import com.prashanna.service_company.dto.request.CursorRequest;

public record PaginationResponse(
        List<CompanyResponse> content,
        CursorRequest nextCursor,
        int pageSize,
        boolean hasNext

) {

}
