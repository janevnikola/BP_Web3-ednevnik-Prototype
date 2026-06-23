package com.nikola.web3ednevnikbackend.service.subjects.impl;

import com.nikola.web3ednevnikbackend.dto.subjects.NastavnikGoPredavaPredmetotResponseDTO;
import com.nikola.web3ednevnikbackend.dto.subjects.PredmetRequestDTO;
import com.nikola.web3ednevnikbackend.dto.subjects.PredmetResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.NastavnikGoPredava_Predmetot;
import com.nikola.web3ednevnikbackend.repository.subjectsAndTeachersRepository.PredmetRepository;
import com.nikola.web3ednevnikbackend.service.subjects.PredmetService;
import com.nikola.web3ednevnikbackend.service.users.NastavnikService;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PredmetServiceImpl implements PredmetService {
    private final PredmetRepository predmetRepository;
    private final NastavnikService nastavnikService;

    public PredmetServiceImpl(PredmetRepository predmetRepository, NastavnikService nastavnikService) {
        this.predmetRepository = predmetRepository;
        this.nastavnikService = nastavnikService;
    }

    @Override
    public List<PredmetResponseDTO> getAllPredmeti() {
        return this.predmetRepository.findAllPredmeti();
    }

    @Override
    public PredmetResponseDTO getPredmetById(UUID id) {
        if(id == null) {
            throw new IllegalArgumentException("Predmet id cannot be null");
        }
        return predmetRepository.findPredmetById(id);
    }

    @Override
    public void deletePredmetById(UUID id) {
        if(id == null) {
            throw new IllegalArgumentException("Predmet id cannot be null");
        }
        PredmetResponseDTO predmetResponseDTO = getPredmetById(id);
        if(predmetResponseDTO == null) {
            throw new IllegalArgumentException("Predmetot so toa id ne postoi");
        }
        this.predmetRepository.deletePredmetByIdButKeepHisRecords(predmetResponseDTO.getId());
    }

    @Override
    public void createPredmet(PredmetRequestDTO predmetRequestDTO) {
        if(predmetRequestDTO == null) {
            throw new IllegalArgumentException("Predmet RequestDTO cannot be null");
        }
        PredmetResponseDTO predmetResponseDTO = this.predmetRepository.findPredmetByNameAndFondCasovi(predmetRequestDTO.getIme(), predmetRequestDTO.getFond_casovi());
        if(predmetResponseDTO != null) {
            throw new IllegalArgumentException("Predmetot  postoi");
        }
        this.predmetRepository.createPredmet(predmetRequestDTO.getIme(),predmetRequestDTO.getFond_casovi(),true);

    }

    @Override
    @Transactional
    public void assignNastavnikToPredmet(UUID predmetId, UUID nastavnikId) {
        if(predmetId == null) {
            throw new IllegalArgumentException("Predmet id cannot be null");
        }

        if(nastavnikId == null) {
            throw new IllegalArgumentException("Nastavnik id cannot be null");
        }
        NastavnikResponseDTO nastavnikResponseDTO = this.nastavnikService.getNastavnikById(nastavnikId);
        PredmetResponseDTO predmetResponseDTO = this.predmetRepository.findPredmetById(predmetId);

        if(nastavnikResponseDTO == null) {
            throw new IllegalArgumentException("nastavnikotne postoi");
        }
        if(predmetResponseDTO == null) {
            throw new IllegalArgumentException("Predmetot ne postoi");
        }
        try{
            this.predmetRepository.assignNastavnik(predmetId,nastavnikId);
        }
        catch (DataIntegrityViolationException e){
            throw new IllegalStateException("Наставникот веќе е доделен на овој предмет.");
        }
    }

    @Override
    public List<NastavnikGoPredavaPredmetotResponseDTO> getAllNastavniciWhoTeachesSubject() {
        return this.predmetRepository.getAllTeachersSubjects();
    }

    @Override
    public List<PredmetResponseDTO> getAllPredmetiZaKlas(UUID classId) {
        return this.predmetRepository.findAllPredmetiZaKlas(classId);
    }
}
