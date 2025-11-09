package com.TaskTracker.dto;

public record ErrResponse (
        int status,
        String message
){
}
