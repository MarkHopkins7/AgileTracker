package com.markhopkins.agiletracker.sprint.exception;

public class SprintNotFoundException extends RuntimeException {
    public SprintNotFoundException(Long id){
        super("Sprint not found with id: " + id);
    }
}
