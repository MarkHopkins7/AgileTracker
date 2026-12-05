package com.markhopkins.agiletracker.project.exception;

public class ProjectHasActiveSprintsException extends RuntimeException {
    public ProjectHasActiveSprintsException(Long id) {
        super("Project with id " + id + " cannot be deleted because it has active sprints.");
    }
}