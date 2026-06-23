package com.nikola.web3ednevnikbackend.service.annoucements;

import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieRequestDTO;
import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieResponseDTO;

import java.util.List;
import java.util.UUID;

public interface SoopstenieService {

    List<SoopstenieResponseDTO> getAllSoopstenija();
    SoopstenieResponseDTO getSoopstenieById(UUID id);
    void createSoopstenie(SoopstenieRequestDTO soopstenieRequestDTO);
    void deleteSoopstenie(UUID id);
}
