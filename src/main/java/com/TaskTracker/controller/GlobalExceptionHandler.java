package com.TaskTracker.controller;


import com.TaskTracker.dto.ErrResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrResponse> illegalArgumentExceptionHandler(RuntimeException exception,WebRequest request){
        ErrResponse errResponse=new ErrResponse(HttpStatus.BAD_REQUEST.value(),exception.getMessage());
        return new ResponseEntity<>(errResponse,HttpStatus.BAD_REQUEST);
    }

}
