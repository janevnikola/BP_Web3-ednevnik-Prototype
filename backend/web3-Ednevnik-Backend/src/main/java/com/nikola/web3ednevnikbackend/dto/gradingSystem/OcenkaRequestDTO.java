package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class OcenkaRequestDTO {
    private Integer ocenka;
    private LocalDate datum;
    private String zabeleska;
    private UUID vnesena_Od;
    private UUID dobienaZaUcenikot_Id;
    private UUID eZaPredmetot_Id;
    private UUID zaAktivnosta_Id;
}
