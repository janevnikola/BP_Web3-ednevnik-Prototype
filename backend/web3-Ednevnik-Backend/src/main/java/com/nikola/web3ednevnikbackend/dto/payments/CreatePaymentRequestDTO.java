package com.nikola.web3ednevnikbackend.dto.payments;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class CreatePaymentRequestDTO {

    @NotNull(message = "Soopstenie id must not be null")
    UUID soopstenieId;
    @NotNull(message = "Roditel id must not be null")
    UUID roditelId;
}
