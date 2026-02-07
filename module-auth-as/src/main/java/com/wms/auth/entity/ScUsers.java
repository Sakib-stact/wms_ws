package com.wms.auth.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.wms.auth.dto.CommonData;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
public class ScUsers extends CommonData {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USER_ID")
    @SequenceGenerator(name = "SEQ_USER_ID", sequenceName = "SEQ_USER", allocationSize = 1)
    private Long userId;
    private String udUserId;
    @NotBlank(message = "firstName can't be empty")
    private String firstName;
    private String lastName;
    @NotBlank(message = "userName can't be empty")
    private String userName;
    @NotBlank(message = "password can't be empty")
    @Size(min = 6, message = "Password should be at least 6 characters")
    private String password;
    private String mobile;
    private String email;
    private String userType;
    private String religion;
    private Integer deptId;
    private String gender;
    private String maritalStatus;
    private String nationality;
    private String presentAddress;
    private String permanentAddress;
    private String userImgLink;
    private LocalDate dob;
    @Column(length = 1, name= "ACTIVE_FLAG")
    private Integer activeFlag;
}
