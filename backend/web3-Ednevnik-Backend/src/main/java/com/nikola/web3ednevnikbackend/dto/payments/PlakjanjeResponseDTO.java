package com.nikola.web3ednevnikbackend.dto.payments;


import com.nikola.web3ednevnikbackend.model.enums.StatusPlakjanje;
import com.nikola.web3ednevnikbackend.model.payments.Plakjanje;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data

public class PlakjanjeResponseDTO {

    private UUID id; //1

    /**
     * Статус на плаќањето:
     * KREIRANO → PLATENO → ODOBRENO → ZAVRSENO
     */
    private StatusPlakjanje status; // 2

    /**
     * Blockchain transaction hash
     */
    private String txHash; // 3

    private BigDecimal iznos; // 4
    private String valuta; // 5


    private Instant platenoNa; //6


    private UUID roditelId; //7


    private UUID soopstenieId; // 8


    private Instant createdAt; // 9
    private String imeRoditel;
    private String prezimeRoditel;


}