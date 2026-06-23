package com.nikola.web3ednevnikbackend.dto.ucenikRezultati;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class OcenkaDetailDTO {
    private UUID id;
    private Integer ocenka;
    private LocalDate datum;
    private String zabeleska;
}
