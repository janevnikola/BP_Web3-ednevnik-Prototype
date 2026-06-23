package com.nikola.web3ednevnikbackend.service.users;

import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.PredmetenNastavnikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.PredmetenNastavnikResponseDTO;
import java.util.List;
import java.util.UUID;

public interface Predmeten_NastavnikService {
    List<PredmetenNastavnikResponseDTO> listAllActivePredmeten_Nastavnik();
    PredmetenNastavnikResponseDTO getPredmeten_NastavnikById(UUID id);
    PredmetenNastavnikResponseDTO createPredmetenNastavnik(PredmetenNastavnikRequestDTO predmetenNastavnikRequestDTO);
    List<PredmetenNastavnikResponseDTO> listAllPredmeten_Nastavnik();

    void removePredmetenNastavnikRoleAndKeepHisRecord(UUID id);

    void toggleActiveStatus(UUID id);

    List<KlasResponseDTO> getListaKlasovi(UUID nastavnikId);
}
