package com.nikola.web3ednevnikbackend.service.users;

import com.nikola.web3ednevnikbackend.dto.users.NastavnikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import java.util.List;
import java.util.UUID;

public interface NastavnikService {
    List<NastavnikResponseDTO> listAllActiveNastavnici();
    NastavnikResponseDTO getNastavnikById(UUID id);
    NastavnikResponseDTO createNastavnik(NastavnikRequestDTO nastavnikRequestDTO);

    void removeNastavnikRoleAndKeepHisRecord(UUID id);
    List<NastavnikResponseDTO> listAllNastavnici();
    void toggleActiveStatus(UUID id);
}
