package com.example.studentmarks.service;

// Used when the requested StudentID does not exist.
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
