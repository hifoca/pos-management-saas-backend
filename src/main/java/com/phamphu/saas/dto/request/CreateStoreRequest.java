package com.phamphu.saas.dto.request;

import com.phamphu.saas.enums.StoreType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
@Setter
public class CreateStoreRequest {

    @NotBlank(message = "Branch name cannot be blank")
    private String branch;

    @NotBlank(message = "Business registration number cannot be blank")
    private String businessRegistrationNumber;

    @NotBlank
    @Email(message = "Invalid email format")
    private String contactEmail;

    @NotBlank(message = "Phone number cannot be blank")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must contain exactly 10 digits")
    private String contactPhone;

    @NotNull(message = "Store type is required")
    private StoreType storeType;



}
