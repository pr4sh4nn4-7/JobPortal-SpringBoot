package com.prashanna.service_company.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CursorRequest {
    @Min(1)
    @Max(100)
    int size = 10;
    String id;
    LocalDateTime createdAt;

}
