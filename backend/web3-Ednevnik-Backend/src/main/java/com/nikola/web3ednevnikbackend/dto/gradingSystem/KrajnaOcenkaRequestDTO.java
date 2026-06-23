package com.nikola.web3ednevnikbackend.dto.gradingSystem;

import com.nikola.web3ednevnikbackend.model.enums.VidKrajnaOcenka;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class KrajnaOcenkaRequestDTO {
    private UUID ocenkaId;

    private VidKrajnaOcenka tip;
}
