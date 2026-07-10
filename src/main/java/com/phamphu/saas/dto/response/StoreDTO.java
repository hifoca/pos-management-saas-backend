package com.phamphu.saas.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StoreDTO {
    private Long id;
    private String brand;
    private String description;
    private String storeType;
    private String storeStatus;
    private String contactEmail;
    private String contactPhone;
    private String logoUrl;
    private String businessRegistrationNumber;

}
