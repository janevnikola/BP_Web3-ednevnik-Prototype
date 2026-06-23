package com.nikola.web3ednevnikbackend.dto.ucenikRezultati;

import com.nikola.web3ednevnikbackend.dto.gradingSystem.FullUsnaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.FullListKrajnaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.FullPismenaOcenkaResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class PredmetRezultatDTO {

    private UUID predmetId;
    private String predmetIme;

    List<FullUsnaOcenkaResponseDTO> usniOcenki;
    List<FullPismenaOcenkaResponseDTO> pismeniOcenki;
    List<FullListKrajnaOcenkaResponseDTO> krajniOcenki;
}
