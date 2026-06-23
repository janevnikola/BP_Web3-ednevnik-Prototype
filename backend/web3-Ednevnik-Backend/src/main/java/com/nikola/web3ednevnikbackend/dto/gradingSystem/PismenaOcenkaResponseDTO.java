package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import com.nikola.web3ednevnikbackend.model.enums.VidPismenoIsprasuvanje;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class PismenaOcenkaResponseDTO {
    private String tema;
    private Integer osvoeniPoeni;
    private Integer maxPoeni;
    private VidPismenoIsprasuvanje vid;

    // od ocenka podatoci
    private Integer ocenka;
    private LocalDate datum;
    private String zabeleska;
}
