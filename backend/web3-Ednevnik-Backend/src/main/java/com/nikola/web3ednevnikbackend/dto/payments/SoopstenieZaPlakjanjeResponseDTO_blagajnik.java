package com.nikola.web3ednevnikbackend.dto.payments;

import com.nikola.web3ednevnikbackend.model.enums.soopstenieZaPlakjanjeStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class SoopstenieZaPlakjanjeResponseDTO_blagajnik {
    private UUID id;

    private String naslov;

    private String sodrzina;

    private BigDecimal iznos;

    private String valuta;

    private LocalDate rokZaPlakjanje;

    private soopstenieZaPlakjanjeStatus status;

    private Boolean active;

    private Instant createdAt;


    private UUID blagajnikId;//kreirano od


    private UUID direktorId;//odobreno od


    private Long brojNaPlakjanja;
}
