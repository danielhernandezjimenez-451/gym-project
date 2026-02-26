package com.dani.memberservice.infrastructure.controllers.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

public class MembersNotFoundException extends RuntimeException{

    public MembersNotFoundException(String message){
        super(message);
    }
}
