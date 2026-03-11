package com.wms.user.infrastructure.adapter.inbound.rest.dto.user;

import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.Gender;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long userId;
    private String userCode;
    private String userName;
    private String userFullName;
    private String email;
    private String mobileNo1;
    private String mobileNo2;
    private String currentAddress;
    private String permanentAddress;
    private String nationality;
    private Gender gender;
    private String avatarUrl;
    private UserStatus status;
    private Integer isActive;
    private Long companyId;
    private Long departmentId;
    private Long createdBy;
    private Instant createdAt;
    private Long updatedBy;
    private Instant updatedAt;
//    private String profileImageUrl;   // full URL built from stored path
    private List<String> attachmentUrls;
}