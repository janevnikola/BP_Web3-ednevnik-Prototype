package com.nikola.web3ednevnikbackend.dto.payments;

import com.nikola.web3ednevnikbackend.model.enums.soopstenieZaPlakjanjeStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SoopstenieZaPlakjanjeResponseDTO_roditel {
    private UUID id;

    private String naslov;

    private String sodrzina;

    private BigDecimal iznos;

    private String valuta;

    private LocalDate rokZaPlakjanje;

    private soopstenieZaPlakjanjeStatus status;

    private Instant createdAt;

    /**
     * kreirano od
     */
    private String blagajnikIme;
    private String blagajnikPrezime;


}
