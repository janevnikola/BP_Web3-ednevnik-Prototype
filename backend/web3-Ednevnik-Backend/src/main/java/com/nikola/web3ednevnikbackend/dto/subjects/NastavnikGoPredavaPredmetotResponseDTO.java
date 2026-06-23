package com.nikola.web3ednevnikbackend.dto.subjects;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class NastavnikGoPredavaPredmetotResponseDTO {
    private UUID nastavnikId;
    private String ime;
    private String prezime;
    private UUID predmetId;
    private String predmetIme;
    private Integer fond_casovi;
}
