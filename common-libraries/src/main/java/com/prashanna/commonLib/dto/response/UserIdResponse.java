package com.prashanna.commonLib.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserIdResponse {
    private String fullName;
    private String URL;

}
