// File: infrastructure/adapter/inbound/rest/dto/user/UserRegistrationRequest.java
package com.wms.user.infrastructure.adapter.inbound.rest.dto.user;

import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegistrationRequest {

    @NotBlank(message = "User code is required")
    @Size(max = 20, message = "User code must not exceed 20 characters")
    private String userCode;

    @NotBlank(message = "Username is required")
    @Size(max = 20, message = "Username must not exceed 20 characters")
    private String userName;

    @NotBlank(message = "Full name is required")
    @Size(max = 50, message = "Full name must not exceed 50 characters")
    private String userFullName;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 200, message = "Password must be between 6 and 200 characters")
    private String password;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Size(max = 50, message = "Email must not exceed 50 characters")
    private String email;

    @Size(max = 20, message = "Mobile number must not exceed 20 characters")
    private String mobileNo1;

    @Size(max = 20, message = "Mobile number must not exceed 20 characters")
    private String mobileNo2;

    @Size(max = 150, message = "Current address must not exceed 150 characters")
    private String currentAddress;

    @Size(max = 150, message = "Permanent address must not exceed 150 characters")
    private String permanentAddress;

    @Size(max = 100, message = "Nationality must not exceed 100 characters")
    private String nationality;

    private Gender gender;

    @Size(max = 250, message = "Avatar URL must not exceed 250 characters")
    private String avatarUrl;
}