package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.PredmetenNastavnikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.PredmetenNastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.repository.usersRepository.KorisnikRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.NastavnikRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.Predmeten_NastavnikRepository;
import com.nikola.web3ednevnikbackend.service.users.NastavnikService;
import com.nikola.web3ednevnikbackend.service.users.Predmeten_NastavnikService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class Predmeten_NastavnikServiceImpl implements Predmeten_NastavnikService {
    private final Predmeten_NastavnikRepository predmetenNastavnikRepository;
    private final NastavnikService nastavnikService;
    private final KorisnikRepository korisnikRepository;
    private final NastavnikRepository nastavnikRepository;

    public Predmeten_NastavnikServiceImpl(Predmeten_NastavnikRepository predmetenNastavnikRepository, NastavnikService nastavnikService, KorisnikRepository korisnikRepository, NastavnikRepository nastavnikRepository) {
        this.predmetenNastavnikRepository = predmetenNastavnikRepository;
        this.nastavnikService = nastavnikService;
        this.korisnikRepository = korisnikRepository;
        this.nastavnikRepository = nastavnikRepository;
    }

    @Override
    public List<PredmetenNastavnikResponseDTO> listAllActivePredmeten_Nastavnik() {
      return  this.predmetenNastavnikRepository.findAllActivePredmetniNastavnici();

    }
    @Override
    public List<PredmetenNastavnikResponseDTO> listAllPredmeten_Nastavnik() {
        return  this.predmetenNastavnikRepository.findAllPredmetniNastavnici();

    }

    @Override
    public PredmetenNastavnikResponseDTO getPredmeten_NastavnikById(UUID id) {
        return this.predmetenNastavnikRepository.findPredmeten_NastavnikById(id);
    }

    @Override
    public PredmetenNastavnikResponseDTO createPredmetenNastavnik(PredmetenNastavnikRequestDTO predmetenNastavnikRequestDTO) {
        if(predmetenNastavnikRequestDTO.getNastavnikId() == null) {
            throw new IllegalArgumentException("Predmeten_Nastavnik id must not be null");
        }
        NastavnikResponseDTO nastavnik = this.nastavnikService.getNastavnikById(predmetenNastavnikRequestDTO.getNastavnikId());
        UUID korisnikId = nastavnik.getId();

        this.predmetenNastavnikRepository.createPredmetenNastavnik(korisnikId, true);

    PredmetenNastavnikResponseDTO predmetenNastavnikResponseDTO = this.getPredmeten_NastavnikById(korisnikId);
    return predmetenNastavnikResponseDTO;


    }

    @Override
    public void removePredmetenNastavnikRoleAndKeepHisRecord(UUID id) {
        if(id == null){
            throw new IllegalArgumentException("Predmeten_Nastavnik id must not be null");
        }
       PredmetenNastavnikResponseDTO predmetenNastavnikResponseDTO = this.getPredmeten_NastavnikById(id);
        if(predmetenNastavnikResponseDTO == null){
            throw new IllegalArgumentException("Predmeten_Nastavnik ne postoi");
        }
        if(!predmetenNastavnikResponseDTO.getActive()){
            throw new IllegalArgumentException("Predmeten_Nastavnik ne e aktiven");
        }
        this.predmetenNastavnikRepository.removePredmetenNastavnikRoleById(id);
        this.nastavnikService.removeNastavnikRoleAndKeepHisRecord(id);
    }

    @Override
    public void toggleActiveStatus(UUID predmetenNastavnikId) {
        if (predmetenNastavnikId == null) {
            throw new IllegalArgumentException("Klasen rakovoditel id cannot be null");
        }

        Boolean predmetenNastavnikStatus = predmetenNastavnikRepository.findActiveStatus(predmetenNastavnikId);
        if(predmetenNastavnikStatus == null) {
            throw new IllegalArgumentException("Klasen rakovoditel ne postoi");
        }
        Boolean newStatus = !predmetenNastavnikStatus;
        this.predmetenNastavnikRepository.updateActiveStatus(predmetenNastavnikId, newStatus);
        this.nastavnikRepository.updateActiveStatus(predmetenNastavnikId, newStatus);
        this.korisnikRepository.updateActiveStatus(predmetenNastavnikId, newStatus);
    }

    @Override
    public List<KlasResponseDTO> getListaKlasovi(UUID nastavnikId) {
         if(nastavnikId == null) {
            throw new IllegalArgumentException("Predmeten_Nastavnik id must not be null");
        }
        PredmetenNastavnikResponseDTO predmetenNastavnikResponseDTO =this.getPredmeten_NastavnikById(nastavnikId);
    if(predmetenNastavnikResponseDTO.getActive() == false){
        throw new IllegalArgumentException("Predmeten_Nastavnik is not active");
    }
        List<KlasResponseDTO> klasovi = this.predmetenNastavnikRepository.getKlasoviActive(nastavnikId);
        return klasovi;
    }
}
