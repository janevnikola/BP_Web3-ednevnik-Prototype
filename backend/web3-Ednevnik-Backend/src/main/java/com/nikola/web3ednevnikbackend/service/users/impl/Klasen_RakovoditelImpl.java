package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.repository.usersRepository.Klasen_RakovoditelRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.KorisnikRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.NastavnikRepository;
import com.nikola.web3ednevnikbackend.service.users.Klasen_RakovoditelService;
import com.nikola.web3ednevnikbackend.service.users.NastavnikService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class Klasen_RakovoditelImpl implements Klasen_RakovoditelService {
    private final Klasen_RakovoditelRepository klasenRakovoditelRepository;
    private final NastavnikService nastavnikService;
    private final NastavnikRepository nastavnikRepository;
    private final KorisnikRepository korisnikRepository;

    public Klasen_RakovoditelImpl(Klasen_RakovoditelRepository klasenRakovoditelRepository, NastavnikService nastavnikService, NastavnikRepository nastavnikRepository, KorisnikRepository korisnikRepository) {
        this.klasenRakovoditelRepository = klasenRakovoditelRepository;
        this.nastavnikService = nastavnikService;
        this.nastavnikRepository = nastavnikRepository;
        this.korisnikRepository = korisnikRepository;
    }

    @Override
    public List<KlasenRakovoditelResponseDTO> listAllActiveKlasen_Rakovoditel() {
        return this.klasenRakovoditelRepository.findAllActiveKlasenRakovoditeli();
    }
    @Override
    public List<KlasenRakovoditelResponseDTO> listAllKlasen_Rakovoditel() {
        return this.klasenRakovoditelRepository.findAllKlasenRakovoditeli();
    }

    @Override
    public KlasenRakovoditelResponseDTO findKlasen_RakovoditelById(UUID id) {
        return this.klasenRakovoditelRepository.findKlasenRakovoditeliById(id);
    }

    @Override
    public KlasenRakovoditelResponseDTO createKlasenRakovoditel(KlasenRakovoditelRequestDTO klasenRakovoditelRequestDTO) {
        if(klasenRakovoditelRequestDTO.getNastavnikId() == null) {
            throw new IllegalArgumentException("Nastavnik id must not be null");
        }
        NastavnikResponseDTO nastavnik = this.nastavnikService.getNastavnikById(klasenRakovoditelRequestDTO.getNastavnikId());
        UUID korisnikId = nastavnik.getId();

        this.klasenRakovoditelRepository.createKlasenRakovoditel(korisnikId, true);
        KlasenRakovoditelResponseDTO klasenRakovoditelResponseDTO = this.findKlasen_RakovoditelById(korisnikId);
        return klasenRakovoditelResponseDTO;
    }

    @Override
    public void removeKlasenRakovoditelRoleAndKeepHisRecord(UUID id) {
        if (id == null){
            throw new  IllegalArgumentException("id must not be null");
        }
       KlasenRakovoditelResponseDTO klasenRakovoditelResponseDTO = this.findKlasen_RakovoditelById(id);
        if(klasenRakovoditelResponseDTO == null){
            throw new IllegalArgumentException("Klasniot rakovoditel ne posti");
        }
        if(!klasenRakovoditelResponseDTO.getActive()){
            throw new IllegalArgumentException("Klasen rakovoditel ne e aktiven");
        }
        this.klasenRakovoditelRepository.removeKlasenRakovoditelRole(id);
        this.nastavnikService.removeNastavnikRoleAndKeepHisRecord(id);
    }

    @Override
    public void addKlasenRakovoditelToAClass(UUID classId, UUID klasenRakovoditelId) {

    }

    @Override
    public void toggleActiveStatus(UUID klasenRakovoditelId) {
        if (klasenRakovoditelId == null) {
            throw new IllegalArgumentException("Klasen rakovoditel id cannot be null");
        }

        Boolean klasenRakovoditelStatus = klasenRakovoditelRepository.findActiveStatus(klasenRakovoditelId);
        if(klasenRakovoditelStatus == null) {
            throw new IllegalArgumentException("Klasen rakovoditel ne postoi");
        }
        Boolean newStatus = !klasenRakovoditelStatus;
        this.klasenRakovoditelRepository.updateActiveStatus(klasenRakovoditelId, newStatus);
        this.nastavnikRepository.updateActiveStatus(klasenRakovoditelId, newStatus);
        this.korisnikRepository.updateActiveStatus(klasenRakovoditelId, newStatus);
    }
}
