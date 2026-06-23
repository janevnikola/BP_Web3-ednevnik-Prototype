package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import com.nikola.web3ednevnikbackend.model.enums.VidKrajnaOcenka;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class KrajnaOcenkaResponseDTO {
    private UUID id;

    private VidKrajnaOcenka tip;


    private Integer ocenkaVrednost;
    private LocalDate datum;
    private String zabeleska;
}
