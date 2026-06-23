package com.nikola.web3ednevnikbackend.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;



@ResponseStatus(HttpStatus.PRECONDITION_FAILED)
public class AdminUserAlreadyExistsException extends RuntimeException {
    public AdminUserAlreadyExistsException() {
        super(String.format("AdminUser already exists"));
    }
}
