package com.banco.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    public ResponseEntity<String> handleCaracterFaltante(CaracterFalatante caracterFalatante){
        return new ResponseEntity<>(caracterFalatante.getMessage(), HttpStatus.BAD_REQUEST);
    }

}
