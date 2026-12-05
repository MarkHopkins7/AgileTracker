package com.markhopkins.agiletracker.security;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.markhopkins.agiletracker.config.JwtConfig;
import com.markhopkins.agiletracker.security.dto.JwtResponse;
import com.markhopkins.agiletracker.security.dto.LoginRequest;
import com.markhopkins.agiletracker.user.UserRepository;
import com.markhopkins.agiletracker.user.exception.UserEmailNotFoundException;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final JwtConfig jwtConfig;

    public JwtResponse loginUser(LoginRequest loginRequest,
            HttpServletResponse response) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
        var user = userRepository.findUserByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UserEmailNotFoundException(loginRequest.getEmail()));

        var accessToken = jwtService.generateAccessToken(user);
        var refreshToken = jwtService.generateRefreshToken(user);

        response.addCookie(buildRefreshCookie(refreshToken.toString(), jwtConfig.getRefreshTokenExpiration()));
        return new JwtResponse(accessToken.toString());
    }

    public void logout(HttpServletResponse response) {
        response.addCookie(buildRefreshCookie("", 0));
    }

    private Cookie buildRefreshCookie(String value, int maxAge) {
        var cookie = new Cookie("refreshToken", value);
        cookie.setHttpOnly(true);
        cookie.setPath("/api/auth/refresh");
        cookie.setMaxAge(maxAge);
        cookie.setSecure(true);
        return cookie;
    }
}
