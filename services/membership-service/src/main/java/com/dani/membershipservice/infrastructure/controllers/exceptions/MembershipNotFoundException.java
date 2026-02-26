package com.dani.membershipservice.infrastructure.controllers.exceptions;

public class MembershipNotFoundException extends RuntimeException{
    public MembershipNotFoundException(String message){
        super(message);
    }
}
