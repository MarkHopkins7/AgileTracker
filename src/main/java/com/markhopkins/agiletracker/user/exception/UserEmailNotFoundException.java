package com.markhopkins.agiletracker.user.exception;

public class UserEmailNotFoundException extends RuntimeException {
    public UserEmailNotFoundException(String email) {
        super("User not found with email: " + email);
    }
}
