package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import com.nikola.web3ednevnikbackend.model.enums.VidUsnoIsprasuvanje;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class FullUsnaOcenkaRequestDTO {

    private Integer ocenka;
    private LocalDate datum;
    private String zabeleska;
    private UUID vnesena_Od;
    private UUID dobienaZaUcenikot_Id;
    private UUID  eZaPredmetot_Id;
    private UUID zaAktivnosta_id;
    private String tema;
    private Integer osvoeni_poeni;
    private Integer max_poeni;
    private VidUsnoIsprasuvanje vidUsnoIsprasuvanje;
}
