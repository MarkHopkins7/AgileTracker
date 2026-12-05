package com.markhopkins.agiletracker.user;

import java.net.URI;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.markhopkins.agiletracker.security.AuthService;
import com.markhopkins.agiletracker.user.dto.UpdateUserRoleRequest;
import com.markhopkins.agiletracker.user.dto.UserRequest;
import com.markhopkins.agiletracker.user.dto.UserResponse;
import com.markhopkins.agiletracker.validation.OnCreate;
import com.markhopkins.agiletracker.validation.OnUpdate;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
@Validated
public class UserController {
    private final UserService userService;
    private final AuthService authService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> findUsersByKeyword(
            @RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(userService.findUsersByKeyword(keyword));
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody @Validated(OnCreate.class) UserRequest request) {
        UserResponse response = userService.createUser(request);
        return ResponseEntity.created(URI.create("/api/users/" + response.getId())).body(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("authentication.principal == #id or hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable @Positive(message = "Invalid id") Long id,
            HttpServletResponse response, Authentication authentication) {
        userService.deleteUser(id);
        if (authentication.getPrincipal().equals(id)) {
            authService.logout(response);
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findUserById(@PathVariable @Positive(message = "Invalid id") Long id) {
        return ResponseEntity.ok(userService.findUserById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id,
            @RequestBody @Validated(OnUpdate.class) UserRequest request) {
        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @PatchMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> updateUserRole(@PathVariable Long id,
            @RequestBody @Valid UpdateUserRoleRequest role) {
        return ResponseEntity.ok(userService.updateUserRole(id, role));
    }

}
