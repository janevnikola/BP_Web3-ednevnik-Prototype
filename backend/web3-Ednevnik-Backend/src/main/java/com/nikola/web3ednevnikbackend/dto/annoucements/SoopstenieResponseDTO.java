package com.nikola.web3ednevnikbackend.dto.annoucements;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class SoopstenieResponseDTO {

    private UUID id;
    private String naslov;
    private String sodrzina;
    private LocalDate kreiranoNa;
    private UUID zaKlasId;
    private UUID postiranoOdId;
   private Boolean active;
}