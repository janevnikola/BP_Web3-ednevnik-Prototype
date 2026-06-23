package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class FullUsnaOcenkaResponseDTO {
   private UUID id;
   private Integer ocenka;
   private LocalDate datum;
   private String zabeleska;
    private UUID vnesena_Od;
   private UUID dobienaZaUcenikot_Id;
    private UUID  eZaPredmetot_Id;
    private String predmetIme;
    private UUID zaAktivnosta_id;
    private String tema;
   private Integer osvoeni_poeni;
   private Integer max_poeni;
   private String vid_isprasuvanje;



}
