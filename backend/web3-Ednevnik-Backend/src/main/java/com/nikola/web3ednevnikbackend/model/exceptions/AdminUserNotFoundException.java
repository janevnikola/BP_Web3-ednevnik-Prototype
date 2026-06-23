package com.nikola.web3ednevnikbackend.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.UUID;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class AdminUserNotFoundException extends RuntimeException {
    public AdminUserNotFoundException(UUID adminUserId) {
        super(String.format("AdminUser with uuid: %s not found", adminUserId));
    }
}
