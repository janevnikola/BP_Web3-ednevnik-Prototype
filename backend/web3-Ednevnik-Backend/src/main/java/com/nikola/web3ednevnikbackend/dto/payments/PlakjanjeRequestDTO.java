package com.nikola.web3ednevnikbackend.dto.payments;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PlakjanjeRequestDTO {


    @NotNull(message = "Родителот е задолжителен")
    private UUID roditelId;


    @NotNull(message = "Соопштението е задолжително")
    private UUID soopstenieId;


    @Size(max = 100, message = "txHash е предолг")
    private String txHash;


    @JsonIgnore
    private BigDecimal iznos;


    @JsonIgnore
    @Size(max = 10)
    private String valuta;

}
