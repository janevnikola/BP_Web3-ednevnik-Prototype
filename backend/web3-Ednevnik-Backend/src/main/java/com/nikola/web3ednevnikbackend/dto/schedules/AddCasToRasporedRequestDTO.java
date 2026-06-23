package com.nikola.web3ednevnikbackend.dto.schedules;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class AddCasToRasporedRequestDTO {
    @NotNull(message = "KlasenRakovoditel id is required")
    private UUID casId;
}
