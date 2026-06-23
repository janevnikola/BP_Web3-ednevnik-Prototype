package com.nikola.web3ednevnikbackend.repository.gradingSystemRepository;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class FullListKrajnaOcenkaResponseDTO {
    private UUID id;
    private Integer ocenka;
    private LocalDate datum;
    private String zabeleska;
    private UUID vnesena_Od;
    private UUID dobienaZaUcenikot_Id;
    private UUID eZaPredmetot_Id;
    private String predmetIme;
    private String tip;
}

