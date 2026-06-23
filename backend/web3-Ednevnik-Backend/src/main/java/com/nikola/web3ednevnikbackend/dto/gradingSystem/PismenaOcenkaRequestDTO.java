package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import com.nikola.web3ednevnikbackend.model.enums.VidPismenoIsprasuvanje;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class PismenaOcenkaRequestDTO {
    private UUID ocenkaId;

    private String tema;
    private Integer osvoeniPoeni;
    private Integer maxPoeni;
    private VidPismenoIsprasuvanje vid;
}
