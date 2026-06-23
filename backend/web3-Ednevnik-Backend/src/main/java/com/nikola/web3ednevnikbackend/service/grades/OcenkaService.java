package com.nikola.web3ednevnikbackend.service.grades;


import com.nikola.web3ednevnikbackend.dto.gradingSystem.*;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.FullListKrajnaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.FullPismenaOcenkaResponseDTO;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public interface OcenkaService {


    List<FullUsnaOcenkaResponseDTO> getAllUsniOcenki();

    List<FullPismenaOcenkaResponseDTO> getAllPismeniOcenki();

    List<FullListKrajnaOcenkaResponseDTO> getAllKrajniOcenki();


    void enterUsnaOcenkaForStudent(UUID id, FullUsnaOcenkaRequestDTO fullUsnaOcenkaRequestDTO);

    void enterPismenaOcenkaForStudent(UUID id, @Valid FullPismenaOcenkaRequestDTO fullPismenaOcenkaRequestDTO);

    void enterKrajnaOcenkaForStudent(UUID id, @Valid FullKrajnaOcenkaRequestDTO fullKrajnaOcenkaRequestDTO);
}
