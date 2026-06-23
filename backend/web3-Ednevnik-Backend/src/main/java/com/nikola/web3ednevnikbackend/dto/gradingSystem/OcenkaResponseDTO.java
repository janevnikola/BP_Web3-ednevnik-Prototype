package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class OcenkaResponseDTO {
    private UUID id;

    @Column(nullable = false)
    private Integer ocenka;

    @Column(nullable = false)
    private LocalDate datum;

    @Column(columnDefinition = "TEXT")
    private String zabeleska;
    private UUID vnesena_Od;
    private UUID dobienaZaUcenikot_Id;
    private UUID eZaPredmetot_Id;
    private UUID zaAktivnosta_Id;
}
