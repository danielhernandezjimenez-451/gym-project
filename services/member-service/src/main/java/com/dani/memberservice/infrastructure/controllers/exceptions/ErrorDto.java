package com.dani.memberservice.infrastructure.controllers.exceptions;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;


@Builder
@Getter
public class ErrorDto {
   private String code;
   private String message;
}
