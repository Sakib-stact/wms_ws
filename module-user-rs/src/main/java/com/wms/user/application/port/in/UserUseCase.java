package com.wms.user.application.port.in;

import com.wms.user.domain.model.User;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserRegistrationRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserUpdateRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.UserStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface UserUseCase {

//    UserEntity register(UserRegistrationRequest request);

    UserEntity create(UserRegistrationRequest request, MultipartFile profilePhoto);

    UserEntity updatePartial(Long userId, UserUpdateRequest request);

    UserEntity getById(Long userId);

    UserEntity getByUserName(String userName);

    UserEntity getByEmail(String email);

    UserEntity getByUserCode(String userCode);

    Page<UserEntity> list(Pageable pageable);

    Page<UserEntity> search(String searchTerm, Pageable pageable);

    void softDelete(Long userId);

    void hardDelete(Long userId);

    UserEntity changeStatus(Long userId, UserStatus newStatus);

    UserEntity register(UserRegistrationRequest request, MultipartFile profilePhoto);


}