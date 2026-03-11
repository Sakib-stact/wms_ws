package com.wms.user.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class User extends BaseEntity {

    private Long userId;
    private String userCode;
    private String userName;
    private String userFullName;
    private String password;
    private String email;
    private String mobileNo1;
    private String mobileNo2;
    private String currentAddress;
    private String permanentAddress;
    private String nationality;
    private String gender;
    private String avatarUrl;
    private String profileImage;
}


