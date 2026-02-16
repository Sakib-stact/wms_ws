package com.wms.auth.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.wms.auth.dto.CommonData;
import com.wms.auth.enums.Gender;
import com.wms.auth.enums.UserStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
@Table(name = "app_user")
public class ScUsers extends CommonData {

//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USER_ID")
//    @SequenceGenerator(name = "SEQ_USER_ID", sequenceName = "SEQ_USER", allocationSize = 1)
//    private Long userId;
//    private String udUserId;
//    @NotBlank(message = "firstName can't be empty")
//    private String firstName;
//    private String lastName;
//    @NotBlank(message = "userName can't be empty")
//    private String userName;
//    @NotBlank(message = "password can't be empty")
//    @Size(min = 6, message = "Password should be at least 6 characters")
//    private String password;
//    private String mobile;
//    private String email;
//    private String userType;
//    private String religion;
//    private Integer deptId;
//    private String gender;
//    private String maritalStatus;
//    private String nationality;
//    private String presentAddress;
//    private String permanentAddress;
//    private String userImgLink;
//    private LocalDate dob;
//    @Column(length = 1, name= "ACTIVE_FLAG")
//    private Integer activeFlag;

    @Id
    @Column(name = "user_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USER_ID")
    @SequenceGenerator(name = "SEQ_USER_ID", sequenceName = "SEQ_USER", allocationSize = 1)
    private Long userId;

    @Column(name = "user_code", length = 20, nullable = false)
    private String userCode;

    @Column(name = "user_name", length = 20, nullable = false)
    private String userName;

    @Column(name = "user_full_name", length = 50)
    private String userFullName;

    @Column(name = "password", length = 200)
    private String password;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "mobile_no_1", length = 20)
    private String mobileNo1;

    @Column(name = "mobile_no_2", length = 20)
    private String mobileNo2;

    @Column(name = "current_address", length = 150)
    private String currentAddress;

    @Column(name = "permanent_address", length = 150)
    private String permanentAddress;

    @Column(name = "nationality", length = 100)
    private String nationality;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "avatar_url", length = 250)
    private String avatarUrl;

    @Enumerated(EnumType.STRING)
    private UserStatus status;


}
