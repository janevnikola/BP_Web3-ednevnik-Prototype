package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import com.nikola.web3ednevnikbackend.model.enums.VidUsnoIsprasuvanje;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class UsnaOcenkaResponseDTO {
    private UUID id;

    private String tema;
    private Integer osvoeniPoeni;
    private Integer maxPoeni;
    private VidUsnoIsprasuvanje vidIsprasuvanje;

    private Integer ocenkaVrednost;
    private String zabeleska;
}
