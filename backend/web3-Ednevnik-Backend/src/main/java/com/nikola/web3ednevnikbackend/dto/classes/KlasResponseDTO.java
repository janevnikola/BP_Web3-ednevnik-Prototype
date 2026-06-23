package com.nikola.web3ednevnikbackend.dto.classes;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class KlasResponseDTO {
    private UUID id;
    private String godinaNaSlusanje;
    private Character paralelka;
    private Integer oddelenie;
    private UUID koristiRasporedId;
    private Boolean active;
    private UUID klasenRakovoditelId;

}
