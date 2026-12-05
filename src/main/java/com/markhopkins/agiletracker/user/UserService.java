package com.markhopkins.agiletracker.user;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.markhopkins.agiletracker.exception.InvalidEnumValueException;
import com.markhopkins.agiletracker.exception.InvalidRequestException;
import com.markhopkins.agiletracker.project.ProjectRepository;
import com.markhopkins.agiletracker.user.dto.UserRequest;
import com.markhopkins.agiletracker.user.dto.UpdateUserRoleRequest;
import com.markhopkins.agiletracker.user.dto.UserOptionResponse;
import com.markhopkins.agiletracker.user.dto.UserResponse;
import com.markhopkins.agiletracker.user.exception.DuplicateUserException;
import com.markhopkins.agiletracker.user.exception.UserEmailNotFoundException;
import com.markhopkins.agiletracker.user.exception.UserNotFoundException;
import com.markhopkins.agiletracker.user.exception.UserOwnsProjectsException;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserService implements UserDetailsService{
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final ProjectRepository projectRepository;
    private final PasswordEncoder passwordEncoder;


    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateUserException("User already exists with email: " + request.getEmail());
        }
        var user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(UserRole.VIEWER)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return userMapper.toUserResponse(userRepository.save(user));
    }

    public List<UserResponse> findUsersByKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return userMapper.toUserResponseList(userRepository.findAllActive());
        }
        return userMapper.toUserResponseList(userRepository.findUsersByKeyword(keyword));
    }

    public List<UserOptionResponse> findAllActiveUsers() {
        return userRepository.findAllActive().stream().map(userMapper::toUserOptionResponse).toList();
    }

    public UserResponse updateUserRole(Long id, UpdateUserRoleRequest request) {
        User user = userRepository.findUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        try {
            UserRole userRole = UserRole.valueOf(request.getRole().toUpperCase());
            user.setRole(userRole);
            return userMapper.toUserResponse(userRepository.save(user));
        } catch (IllegalArgumentException e) {
            throw new InvalidEnumValueException("Invalid role. Valid roles are: " + Arrays.toString(UserRole.values()));
        }
    }

    public UserResponse findUserById(Long id) {
        return userMapper.toUserResponse(
                userRepository.findUserById(id)
                        .orElseThrow(() -> new UserNotFoundException(id)));
    }

    public void deleteUser(Long id) {
        var user = userRepository.findUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        if (projectRepository.existsByOwnerIdAndIsDeletedFalse(id)) {
            throw new UserOwnsProjectsException(id);
        }
        user.setIsDeleted(true);
        user.setDeletedAt(LocalDateTime.now());
        userRepository.save(user);
    }

    public UserResponse updateUser(Long id, UserRequest request) {
        if ((request.getName() == null || request.getName().isBlank()) &&
                (request.getEmail() == null || request.getEmail().isBlank())) {
            throw new InvalidRequestException("At least one field must be provided for update");
        }
        var user = userRepository.findUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        if (request.getName() != null && !request.getName().isBlank()) {
            user.setName(request.getName());
        }
        if (StringUtils.hasText(request.getEmail())) {
            if (!request.getEmail().equalsIgnoreCase(user.getEmail()) &&
                    userRepository.existsByEmail(request.getEmail())) {
                throw new DuplicateUserException("User already exists with email: " + request.getEmail());
            }
            user.setEmail(request.getEmail());
        }
        user.setUpdatedAt(LocalDateTime.now());
        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var user = userRepository.findUserByEmail(email).orElseThrow(() -> new UserEmailNotFoundException(email));
        return user;
    }
}
