package com.markhopkins.agiletracker.user.exception;

public class DuplicateUserException extends RuntimeException {
    public DuplicateUserException(String message){
        super(message);
    }

}
