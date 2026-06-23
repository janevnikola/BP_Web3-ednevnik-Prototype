package com.nikola.web3ednevnikbackend.dto.classes;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class UcenikAddToKlasRequestDTO {
    @NotNull(message = "Student id is required")
    private UUID ucenikId;
}
