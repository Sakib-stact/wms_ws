package com.wms.user.application.service;

import com.wms.commons.dto.FileType;
import com.wms.commons.dto.FileUploadResponse;
import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.commons.exception.ValidationFailedException;
import com.wms.commons.service.FileStorageService;
import com.wms.user.application.port.in.UserUseCase;
import com.wms.user.application.port.out.UserRepositoryPort;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserRegistrationRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserUpdateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.UserMapper;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserAttachmentEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.UserStatus;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.repo.UserAttachmentJpaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@Slf4j
public class UserService implements UserUseCase {

    private final UserRepositoryPort          repo;
    private final PasswordEncoder             passwordEncoder;
    private final UserAttachmentJpaRepository attachmentRepo;
    private final FileStorageService          fileStorageService;
    private final UserMapper userMapper;

    public UserService(UserRepositoryPort repo, PasswordEncoder passwordEncoder, UserAttachmentJpaRepository attachmentRepo, FileStorageService fileStorageService, UserMapper userMapper) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
        this.attachmentRepo = attachmentRepo;
        this.fileStorageService = fileStorageService;
        this.userMapper = userMapper;
    }

    // -------------------------------------------------------------------------
    // UserUseCase implementations
    // -------------------------------------------------------------------------


    @Override
    @Transactional
    public UserEntity create(UserRegistrationRequest request, MultipartFile profilePhoto) {
        return register(request,  profilePhoto);
    }

    @Override
    @Transactional
    public UserEntity updatePartial(Long userId, UserUpdateRequest request) {
        log.info("Updating user with ID: {}", userId);

        UserEntity user = repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));

        if (request.getEmail() != null && !request.getEmail().equals(user.getEmail()))
            if (repo.existsByEmail(request.getEmail()))
                throw new ValidationFailedException("Email already exists");

        if (request.getUserName() != null && !request.getUserName().equals(user.getUserName()))
            if (repo.existsByUserName(request.getUserName()))
                throw new ValidationFailedException("Username already exists");

        userMapper.updateEntity(user, request);

        if (request.getPassword() != null)
            user.setPassword(passwordEncoder.encode(request.getPassword()));

        UserEntity updated = repo.save(user);
        log.info("User updated successfully with ID: {}", updated.getUserId());
        return updated;
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getById(Long userId) {
        return repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getByUserName(String userName) {
        return repo.findByUserName(userName)
                .orElseThrow(() -> new NotFoundException("User not found with username: " + userName));
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found with email: " + email));
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getByUserCode(String userCode) {
        return repo.findByUserCode(userCode)
                .orElseThrow(() -> new NotFoundException("User not found with code: " + userCode));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserEntity> list(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserEntity> search(String searchTerm, Pageable pageable) {
        return repo.search(searchTerm, pageable);
    }

    @Override
    @Transactional
    public void softDelete(Long userId) {
        log.info("Soft deleting user with ID: {}", userId);
        UserEntity user = repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));
        try {
            repo.delete(user);
            log.info("User soft deleted successfully with ID: {}", userId);
        } catch (Exception ex) {
            log.error("User softDelete: ", ex);
            throw new ActionFailedException("User delete failed");
        }
    }

    @Override
    @Transactional
    public void hardDelete(Long userId) {
        log.info("Hard deleting user with ID: {}", userId);
        if (!repo.existsById(userId))
            throw new NotFoundException("User not found with ID: " + userId);
        try {
            repo.deleteById(userId);
            log.info("User hard deleted successfully with ID: {}", userId);
        } catch (Exception ex) {
            log.error("User hardDelete: ", ex);
            throw new ActionFailedException("User delete failed");
        }
    }

    @Override
    @Transactional
    public UserEntity changeStatus(Long userId, UserStatus newStatus) {
        log.info("Changing user status for ID: {} to {}", userId, newStatus);
        UserEntity user = repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));
        user.setStatus(newStatus);
        return repo.save(user);
    }

    // -------------------------------------------------------------------------
    // File upload methods
    // -------------------------------------------------------------------------

    @Override
    @Transactional
    public UserEntity register(UserRegistrationRequest request, MultipartFile profilePhoto) {

        if (repo.existsByUserName(request.getUserName()))
            throw new ValidationFailedException("Username already exists");
        if (repo.existsByEmail(request.getEmail()))
            throw new ValidationFailedException("Email already exists");
        if (repo.existsByUserCode(request.getUserCode()))
            throw new ValidationFailedException("User code already exists");

        UserEntity user = new UserEntity();
        user.setUserCode(request.getUserCode());
        user.setUserName(request.getUserName());
        user.setUserFullName(request.getUserFullName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setMobileNo1(request.getMobileNo1());
        user.setMobileNo2(request.getMobileNo2());
        user.setCurrentAddress(request.getCurrentAddress());
        user.setPermanentAddress(request.getPermanentAddress());
        user.setNationality(request.getNationality());
        user.setGender(request.getGender());
        user.setStatus(UserStatus.ACTIVE);

        user = repo.save(user);

        if (profilePhoto != null && !profilePhoto.isEmpty()) {
            FileUploadResponse uploaded = fileStorageService.save(profilePhoto, FileType.USER_PROFILE_IMAGE);

            user.setAvatarUrl(uploaded.getFilePath());
            repo.save(user);

            UserAttachmentEntity attachment = new UserAttachmentEntity();
            attachment.setUser(user);
            attachment.setFilePath(uploaded.getFilePath());
            attachmentRepo.save(attachment);

            // FIX: add to in-memory list so toUserResponse() can build attachmentUrls correctly
            user.getAttachments().add(attachment);

            log.info("Profile photo saved for user {}: {}", user.getUserName(), uploaded.getFilePath());
        }

        return user;
    }

    @Transactional
    public UserEntity updateProfilePhoto(Long userId, MultipartFile newPhoto) {
        UserEntity user = repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));

        if (user.getAvatarUrl() != null)
            fileStorageService.delete(user.getAvatarUrl());

        FileUploadResponse uploaded = fileStorageService.save(newPhoto, FileType.USER_PROFILE_IMAGE);

        user.setAvatarUrl(uploaded.getFilePath());
        repo.save(user);

        UserAttachmentEntity attachment = new UserAttachmentEntity();
        attachment.setUser(user);
        attachment.setFilePath(uploaded.getFilePath());
        attachmentRepo.save(attachment);

        user.getAttachments().add(attachment);

        log.info("Profile photo updated for user ID {}: {}", userId, uploaded.getFilePath());
        return user;
    }

    // -------------------------------------------------------------------------
    // Helper — builds UserResponse with file URLs
    // -------------------------------------------------------------------------

    public UserResponse toUserResponse(UserEntity user) {
        return userMapper.toResponse(user);
    }

//    public UserResponse toUserResponse(UserEntity user) {
//        List<String> attachmentUrls = user.getAttachments().stream()
//                .map(a -> fileStorageService.buildUrl(a.getFilePath()))
//                .toList();
//        return UserMapper.toResponse(
//                user,
//                fileStorageService.buildUrl(user.getAvatarUrl()),
//                attachmentUrls
//        );
//    }
}