package com.markhopkins.agiletracker.user.exception;

public class UserOwnsProjectsException extends RuntimeException{
    public UserOwnsProjectsException(Long id){
        super("User with id " + id + " cannot be deleted because they own active projects.");
    }
}
