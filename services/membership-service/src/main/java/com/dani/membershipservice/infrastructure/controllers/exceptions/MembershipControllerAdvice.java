package com.dani.membershipservice.infrastructure.controllers.exceptions;

import com.dani.membershipservice.infrastructure.controllers.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class MembershipControllerAdvice {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        Map<String, String> mapErrors = new HashMap<>();
        exception.getBindingResult().getAllErrors().forEach((error) -> {
                    String key = ((FieldError) error).getField();
                    String value = error.getDefaultMessage();
                    mapErrors.put(key, value);
                }
        );
        return new ResponseEntity<>(mapErrors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MembershipNotFoundException.class)
    public ResponseEntity<ErrorDto> handleMembershipNotFoundException(MembershipNotFoundException exception){
        ErrorDto error = ErrorDto.builder()
                .code("M-404")
                .message(exception.getMessage())
                .build();
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }


}
