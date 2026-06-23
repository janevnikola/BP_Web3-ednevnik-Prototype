package com.nikola.web3ednevnikbackend.repository.gradingSystemRepository;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class FullPismenaOcenkaResponseDTO {
    private UUID id;
    private Integer ocenka;
    private LocalDate datum;
    private String zabeleska;
    private UUID vnesena_Od;
    private UUID dobienaZaUcenikot_Id;
    private String predmetIme;

    private UUID  eZaPredmetot_Id;
    private UUID zaAktivnosta_id;
    private String tema;

    private Integer osvoeni_poeni;
    private Integer max_poeni;
    private String vid;
}
