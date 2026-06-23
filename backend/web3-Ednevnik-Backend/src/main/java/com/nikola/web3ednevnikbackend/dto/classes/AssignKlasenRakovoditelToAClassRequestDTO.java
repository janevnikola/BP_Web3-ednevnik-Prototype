package com.nikola.web3ednevnikbackend.dto.classes;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class AssignKlasenRakovoditelToAClassRequestDTO {
    @NotNull(message = "KlasenRakovoditel id is required")
    private UUID klasenRakovoditelId;
}
