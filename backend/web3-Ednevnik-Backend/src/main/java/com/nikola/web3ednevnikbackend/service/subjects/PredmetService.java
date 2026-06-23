package com.nikola.web3ednevnikbackend.service.subjects;

import com.nikola.web3ednevnikbackend.dto.subjects.NastavnikGoPredavaPredmetotResponseDTO;
import com.nikola.web3ednevnikbackend.dto.subjects.PredmetRequestDTO;
import com.nikola.web3ednevnikbackend.dto.subjects.PredmetResponseDTO;
import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.NastavnikGoPredava_Predmetot;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface PredmetService {
    List<PredmetResponseDTO> getAllPredmeti();
    PredmetResponseDTO getPredmetById(UUID id);
    void deletePredmetById(UUID id);

    void createPredmet(@Valid PredmetRequestDTO predmetRequestDTO);

    void assignNastavnikToPredmet(UUID predmetId, UUID nastavnikId);

    List<NastavnikGoPredavaPredmetotResponseDTO> getAllNastavniciWhoTeachesSubject();

    List<PredmetResponseDTO> getAllPredmetiZaKlas(UUID classId);
}
