package com.nikola.web3ednevnikbackend.dto.payments;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SubmitTXHashRequestDTO {
    @NotNull(message = "Tx hash must not be null")
    String txHash;
}
