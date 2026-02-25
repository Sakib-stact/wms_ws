package com.wms.user.application.service;

import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.commons.exception.ValidationFailedException;
import com.wms.user.application.port.in.UserUseCase;
import com.wms.user.application.port.out.UserRepositoryPort;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserRegistrationRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserUpdateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.UserMapper;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.UserStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class UserService implements UserUseCase {

    private final UserRepositoryPort repo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepositoryPort repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UserEntity register(UserRegistrationRequest request) {
        log.info("Registering new user with username: {}", request.getUserName());

        if (repo.existsByUserName(request.getUserName())) {
            throw new ValidationFailedException("Username already exists");
        }

        if (repo.existsByEmail(request.getEmail())) {
            throw new ValidationFailedException("Email already exists");
        }

        if (repo.existsByUserCode(request.getUserCode())) {
            throw new ValidationFailedException("User code already exists");
        }

        UserEntity user = UserMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setStatus(UserStatus.ACTIVE);

        UserEntity savedUser = repo.save(user);
        log.info("User registered successfully with ID: {}", savedUser.getUserId());

        return savedUser;
    }

    @Override
    @Transactional
    public UserEntity create(UserRegistrationRequest request) {
        return register(request);
    }

    @Override
    @Transactional
    public UserEntity updatePartial(Long userId, UserUpdateRequest request) {
        log.info("Updating user with ID: {}", userId);

        UserEntity user = repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));

        if (request.getEmail() != null && !request.getEmail().equals(user.getEmail())) {
            if (repo.existsByEmail(request.getEmail())) {
                throw new ValidationFailedException("Email already exists");
            }
        }

        if (request.getUserName() != null && !request.getUserName().equals(user.getUserName())) {
            if (repo.existsByUserName(request.getUserName())) {
                throw new ValidationFailedException("Username already exists");
            }
        }

        UserMapper.updateEntity(user, request);

        if (request.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        UserEntity updatedUser = repo.save(user);
        log.info("User updated successfully with ID: {}", updatedUser.getUserId());

        return updatedUser;
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getById(Long userId) {
        log.info("Fetching user with ID: {}", userId);
        return repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getByUserName(String userName) {
        log.info("Fetching user with username: {}", userName);
        return repo.findByUserName(userName)
                .orElseThrow(() -> new NotFoundException("User not found with username: " + userName));
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getByEmail(String email) {
        log.info("Fetching user with email: {}", email);
        return repo.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found with email: " + email));
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getByUserCode(String userCode) {
        log.info("Fetching user with code: {}", userCode);
        return repo.findByUserCode(userCode)
                .orElseThrow(() -> new NotFoundException("User not found with code: " + userCode));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserEntity> list(Pageable pageable) {
        log.info("Fetching all users with pagination");
        return repo.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserEntity> search(String searchTerm, Pageable pageable) {
        log.info("Searching users with term: {}", searchTerm);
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

        if (!repo.existsById(userId)) {
            throw new NotFoundException("User not found with ID: " + userId);
        }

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
        UserEntity updatedUser = repo.save(user);
        log.info("User status changed successfully for ID: {}", userId);

        return updatedUser;
    }
}