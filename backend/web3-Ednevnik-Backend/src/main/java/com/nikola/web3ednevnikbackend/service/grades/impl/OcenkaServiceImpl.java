package com.nikola.web3ednevnikbackend.service.grades.impl;

import com.nikola.web3ednevnikbackend.dto.gradingSystem.*;
import com.nikola.web3ednevnikbackend.dto.users.UcenikResponseDTO;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.*;
import com.nikola.web3ednevnikbackend.service.grades.OcenkaService;
import com.nikola.web3ednevnikbackend.service.users.UcenikService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OcenkaServiceImpl implements OcenkaService {
    private final OcenkaRepository ocenkaRepository;
    private final UsnaOcenkaRepository usnaOcenkaRepository;
    private final PismenaOcenkaRepository pismenaOcenkaRepository;
    private final KrajnaOcenkaRepository krajnaOcenkaRepository;
    private final UcenikService ucenikService;

    public OcenkaServiceImpl(OcenkaRepository ocenkaRepository, UsnaOcenkaRepository usnaOcenkaRepository, PismenaOcenkaRepository pismenaOcenkaRepository, KrajnaOcenkaRepository krajnaOcenkaRepository, UcenikService ucenikService) {
        this.ocenkaRepository = ocenkaRepository;
        this.usnaOcenkaRepository = usnaOcenkaRepository;
        this.pismenaOcenkaRepository = pismenaOcenkaRepository;
        this.krajnaOcenkaRepository = krajnaOcenkaRepository;
        this.ucenikService = ucenikService;
    }


    public List<FullUsnaOcenkaResponseDTO> getAllUsniOcenki() {
        return this.ocenkaRepository.findAllUsniOcenki();
    }

    public List<FullPismenaOcenkaResponseDTO> getAllPismeniOcenki() {
        return this.ocenkaRepository.findAllPismeniOcenki();
    }

    public List<FullListKrajnaOcenkaResponseDTO> getAllKrajniOcenki() {
        return this.ocenkaRepository.findAllKrajniOcenki();
    }


    @Override
    public void enterUsnaOcenkaForStudent(UUID ucenikId, FullUsnaOcenkaRequestDTO fullUsnaOcenkaRequestDTO) {
        if (ucenikId == null) {
            throw new IllegalArgumentException("ucenikId is null");
        }
        if (fullUsnaOcenkaRequestDTO == null) {
            throw new IllegalArgumentException("Request is null");
        }

        if (fullUsnaOcenkaRequestDTO.getOcenka() == null || fullUsnaOcenkaRequestDTO.getOcenka() < 1 || fullUsnaOcenkaRequestDTO.getOcenka() > 5) {
            throw new IllegalArgumentException("Invalid ocenka");
        }

        if (fullUsnaOcenkaRequestDTO.getOsvoeni_poeni() > fullUsnaOcenkaRequestDTO.getMax_poeni()) {
            throw new IllegalArgumentException("Invalid points");
        }

        UcenikResponseDTO ucenik = this.ucenikService.getUcenikById(ucenikId);
        if (ucenik == null) {
            throw new IllegalArgumentException("Ucenik not found");
        }

        this.ocenkaRepository.createOcenka(fullUsnaOcenkaRequestDTO.getOcenka(), fullUsnaOcenkaRequestDTO.getDatum(), fullUsnaOcenkaRequestDTO.getZabeleska(), fullUsnaOcenkaRequestDTO.getVnesena_Od(), fullUsnaOcenkaRequestDTO.getDobienaZaUcenikot_Id(), fullUsnaOcenkaRequestDTO.getEZaPredmetot_Id(), fullUsnaOcenkaRequestDTO.getZaAktivnosta_id());

        //insert in usna ocenka
        UUID insertedId = this.ocenkaRepository.getOcenkaByUcenikAndAktivnost(fullUsnaOcenkaRequestDTO.getDobienaZaUcenikot_Id(), fullUsnaOcenkaRequestDTO.getZaAktivnosta_id());

        this.usnaOcenkaRepository.insertUsnaOcenka(insertedId, fullUsnaOcenkaRequestDTO.getTema(), fullUsnaOcenkaRequestDTO.getOsvoeni_poeni(), fullUsnaOcenkaRequestDTO.getMax_poeni(), String.valueOf(fullUsnaOcenkaRequestDTO.getVidUsnoIsprasuvanje()));
    }

    @Override
    public void enterPismenaOcenkaForStudent(UUID id, FullPismenaOcenkaRequestDTO fullPismenaOcenkaRequestDTO) {

        if (id == null) {
            throw new IllegalArgumentException("ucenikId is null");
        }
        if (fullPismenaOcenkaRequestDTO == null) {
            throw new IllegalArgumentException("Request is null");
        }

        if (fullPismenaOcenkaRequestDTO.getOcenka() == null || fullPismenaOcenkaRequestDTO.getOcenka() < 1 || fullPismenaOcenkaRequestDTO.getOcenka() > 5) {
            throw new IllegalArgumentException("Invalid ocenka");
        }

        if (fullPismenaOcenkaRequestDTO.getOsvoeni_poeni() > fullPismenaOcenkaRequestDTO.getMax_poeni()) {
            throw new IllegalArgumentException("Invalid points");
        }

        UcenikResponseDTO ucenik = this.ucenikService.getUcenikById(id);
        if (ucenik == null) {
            throw new IllegalArgumentException("Ucenik not found");
        }

        this.ocenkaRepository.createOcenka(fullPismenaOcenkaRequestDTO.getOcenka(), fullPismenaOcenkaRequestDTO.getDatum(), fullPismenaOcenkaRequestDTO.getZabeleska(), fullPismenaOcenkaRequestDTO.getVnesena_Od(), fullPismenaOcenkaRequestDTO.getDobienaZaUcenikot_Id(), fullPismenaOcenkaRequestDTO.getEZaPredmetot_Id(), fullPismenaOcenkaRequestDTO.getZaAktivnosta_id());

        //insert in usna ocenka
        UUID insertedId = this.ocenkaRepository.getOcenkaByUcenikAndAktivnost(fullPismenaOcenkaRequestDTO.getDobienaZaUcenikot_Id(), fullPismenaOcenkaRequestDTO.getZaAktivnosta_id());

        this.pismenaOcenkaRepository.insertPismenaOcenka(insertedId, fullPismenaOcenkaRequestDTO.getTema(), fullPismenaOcenkaRequestDTO.getOsvoeni_poeni(), fullPismenaOcenkaRequestDTO.getMax_poeni(), String.valueOf(fullPismenaOcenkaRequestDTO.getVid()));


    }

    @Override
    public void enterKrajnaOcenkaForStudent(UUID id, FullKrajnaOcenkaRequestDTO fullKrajnaOcenkaRequestDTO) {
        if (id == null) {
            throw new IllegalArgumentException("ucenikId is null");
        }
        if (fullKrajnaOcenkaRequestDTO == null) {
            throw new IllegalArgumentException("Request is null");
        }

        if (fullKrajnaOcenkaRequestDTO.getOcenka() == null || fullKrajnaOcenkaRequestDTO.getOcenka() < 1 || fullKrajnaOcenkaRequestDTO.getOcenka() > 5) {
            throw new IllegalArgumentException("Invalid ocenka");
        }


        UcenikResponseDTO ucenik = this.ucenikService.getUcenikById(id);
        if (ucenik == null) {
            throw new IllegalArgumentException("Ucenik not found");
        }
        UUID ocenkaId = UUID.randomUUID();

        this.ocenkaRepository.createOcenkaWithId(ocenkaId, fullKrajnaOcenkaRequestDTO.getOcenka(), fullKrajnaOcenkaRequestDTO.getDatum(), fullKrajnaOcenkaRequestDTO.getZabeleska(), fullKrajnaOcenkaRequestDTO.getVnesena_Od(), fullKrajnaOcenkaRequestDTO.getDobienaZaUcenikot_Id(), fullKrajnaOcenkaRequestDTO.getEZaPredmetot_Id()

        );


        this.krajnaOcenkaRepository.createKrajnaOcenka(ocenkaId, String.valueOf(fullKrajnaOcenkaRequestDTO.getTip()));

    }
}
