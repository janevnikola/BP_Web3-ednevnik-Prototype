package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.users.*;
import com.nikola.web3ednevnikbackend.repository.usersRepository.RoditelRepository;
import com.nikola.web3ednevnikbackend.service.users.Direktor_AdminService;
import com.nikola.web3ednevnikbackend.service.users.KorisnikService;
import com.nikola.web3ednevnikbackend.service.users.RoditelService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RoditelServiceImpl implements RoditelService {
    private final RoditelRepository roditelRepository;
    private final Direktor_AdminService direktorAdminService;
    private final KorisnikService korisnikService;
    private final PasswordEncoder passwordEncoder;

    public RoditelServiceImpl(RoditelRepository roditelRepository, Direktor_AdminService direktorAdminService, KorisnikService korisnikService, PasswordEncoder passwordEncoder) {
        this.roditelRepository = roditelRepository;
        this.direktorAdminService = direktorAdminService;
        this.korisnikService = korisnikService;

        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<RoditelResponseDTO> listAllActiveRoditeli() {
        return this.roditelRepository.findAllActiveRoditeli();
    }
    @Override
    public List<RoditelResponseDTO> listAllRoditeli() {
        return this.roditelRepository.findAllRoditeli();
    }

    @Override
    public RoditelResponseDTO getRoditelById(UUID id) {
        if(id == null) {
            throw new IllegalArgumentException("id is null");
        }
        return this.roditelRepository.findRoditelById(id);
    }

    @Override
    public RoditelResponseDTO createRoditel(RoditelRequestDTO roditelRequestDTO) {

        String encodedPass = passwordEncoder.encode( roditelRequestDTO.getLozinka());
        this.direktorAdminService.getDirektorAdminById(roditelRequestDTO.getKreiranOdId());

        KorisnikRequestDTO korisnikDto = new KorisnikRequestDTO(
                roditelRequestDTO.getE_posta(),
                encodedPass,
                roditelRequestDTO.getIme(),
                roditelRequestDTO.getPrezime(),
                roditelRequestDTO.getPol(),
                roditelRequestDTO.getAdresa(),
                roditelRequestDTO.getKreiranOdId()

        );
        KorisnikResponseDTO korisnik = korisnikService.createKorisnik(korisnikDto);
        UUID korisnikId = korisnik.getId();

        String metamusk = "SET LATER";
        this.roditelRepository.createRoditel(korisnikId,true,metamusk);

      RoditelResponseDTO roditelResponseDTO = this.roditelRepository.findRoditelById(korisnikId);
       return roditelResponseDTO;
    }

    @Override
    public void deleteRoditelRoleButKeepHisRecords(UUID id) {
        if(id == null){
            throw new IllegalArgumentException("id is null");
        }
        RoditelResponseDTO roditelResponseDTO = this.getRoditelById(id);
        if(roditelResponseDTO == null){
            throw new IllegalArgumentException("Roditelot ne postoi");
        }
        if(!roditelResponseDTO.getActive()){
            throw new IllegalArgumentException("Roditelot ne e aktiven");
        }
        this.roditelRepository.deleteRoditelButKeepRecords(id);
        this.korisnikService.deleteKorisnikButKeepHisRecord(id);
    }

    @Override
    public void toggleActiveStatus(UUID roditelId) {
        if (roditelId == null) {
            throw new IllegalArgumentException("Ucenik id cannot be null");
        }

        Boolean roditelStatus = roditelRepository.findActiveStatus(roditelId);
        if(roditelStatus == null) {
            throw new IllegalArgumentException("Ucenikot ne postoi");
        }
        Boolean newStatus = !roditelStatus;
        this.roditelRepository.updateActiveStatus(roditelId, newStatus);
        this.korisnikService.updateActiveStatus(roditelId, newStatus);
    }

    @Override
    public void updateMetamuskAddress(UUID roditelId, String normalizedAddress) {
        if(normalizedAddress == null || normalizedAddress.isEmpty()){
            throw new IllegalArgumentException("normalizedAddress is null or empty");
        }
        if (roditelId == null) {
            throw new IllegalArgumentException("roditelId is null");
        }
        this.roditelRepository.updateWalletAddress(roditelId, normalizedAddress);
    }

    @Override
    public void unlinkMetamuskAddress(UUID roditelId){
        if(roditelId == null){
            throw new IllegalArgumentException("roditelId is null");
        }
        RoditelResponseDTO roditelResponseDTO = this.getRoditelById(roditelId);
        if(roditelResponseDTO.getMetamusk_adresa().isEmpty()){
            throw new IllegalArgumentException("metamusk adresa ne postoi");
        }
        this.roditelRepository.updateWalletAddress(roditelId,null);
    }
}
