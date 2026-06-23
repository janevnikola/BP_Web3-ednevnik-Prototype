package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.users.KorisnikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.KorisnikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.KorisnikSecurityDTO;
import com.nikola.web3ednevnikbackend.repository.usersRepository.KorisnikRepository;
import com.nikola.web3ednevnikbackend.service.users.Direktor_AdminService;
import com.nikola.web3ednevnikbackend.service.users.KorisnikService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class KorisnikServiceImpl implements KorisnikService {

    private final KorisnikRepository korisnikRepository;
    private final Direktor_AdminService direktorAdminService;
    private final PasswordEncoder passwordEncoder;

    public KorisnikServiceImpl(KorisnikRepository korisnikRepository, Direktor_AdminService direktorAdminService, PasswordEncoder passwordEncoder) {
        this.korisnikRepository = korisnikRepository;
        this.direktorAdminService = direktorAdminService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<KorisnikResponseDTO> listAllKorisnici() {
        return this.korisnikRepository.findAllKorisnici();
    }

    @Override
    public KorisnikResponseDTO getKorisnikById(UUID id) {
        return this.korisnikRepository.findKorisnikById(id);
    }

    @Override
    public KorisnikResponseDTO createKorisnik(KorisnikRequestDTO korisnikRequestDTO) {
        if(korisnikRequestDTO.getE_posta() == null || korisnikRequestDTO.getE_posta().isEmpty() ||
                korisnikRequestDTO.getLozinka() == null || korisnikRequestDTO.getLozinka().isEmpty() ||
                korisnikRequestDTO.getIme() == null || korisnikRequestDTO.getIme().isEmpty() ||
                korisnikRequestDTO.getPrezime() == null || korisnikRequestDTO.getPrezime().isEmpty() ||
                korisnikRequestDTO.getPol() == null || korisnikRequestDTO.getPol().isEmpty() ||
                korisnikRequestDTO.getAdresa() == null || korisnikRequestDTO.getAdresa().isEmpty() ||
                korisnikRequestDTO.getKreiranOdId() == null) {
            throw new IllegalArgumentException("invalid korisnik data");
        }
        String encodedPass = passwordEncoder.encode( korisnikRequestDTO.getLozinka());
       this.korisnikRepository.createKorisnik(
               korisnikRequestDTO.getE_posta(),
               korisnikRequestDTO.getLozinka(),
               korisnikRequestDTO.getIme(),
               korisnikRequestDTO.getPrezime(),
               korisnikRequestDTO.getPol(),
               korisnikRequestDTO.getAdresa(),
               korisnikRequestDTO.getKreiranOdId(),
               true
       );

       UUID korisnikId = this.korisnikRepository.findKorisnikIdByEmail(korisnikRequestDTO.getE_posta());
       return new KorisnikResponseDTO(
               korisnikId,
               korisnikRequestDTO.getE_posta(),
               korisnikRequestDTO.getIme(),
               korisnikRequestDTO.getPrezime(),
               korisnikRequestDTO.getPol(),
               korisnikRequestDTO.getAdresa(),
               korisnikRequestDTO.getKreiranOdId(),
               true
       );

    }

    @Override
    public UUID findKorisnikByEPosta(String ePosta) {
        if(ePosta == null || ePosta.isEmpty()) {
            throw new IllegalArgumentException("invalid e-posta data");
        }
        return this.korisnikRepository.findKorisnikIdByEmail(ePosta);
    }
    @Override
    public void deleteKorisnikButKeepHisRecord(UUID id){
        if(id == null) {
            throw new IllegalArgumentException("invalid id");
        }
        KorisnikResponseDTO korisnikResponseDTO = this.getKorisnikById(id);
        if(korisnikResponseDTO == null) {
            throw new IllegalArgumentException("Korisnikot ne postoi vo sistemot");
        }
        if(!korisnikResponseDTO.getActive()){
           throw new IllegalArgumentException("Korisnikot ne e active");
        }
        this.korisnikRepository.deleteKorisnikByIdButKeepTheRecord(id);

    }

    @Override
    public KorisnikSecurityDTO getKorisnikSecurityDTOByEmail(String ePosta) {
        if(ePosta == null || ePosta.isEmpty()) {
            throw new IllegalArgumentException("invalid e-posta data");
        }
        return this.korisnikRepository.getKorisnikSecurityByEmail(ePosta).orElse(null);
    }

    @Override
    public void updateActiveStatus(UUID korisnikId, Boolean newStatus) {
        if (korisnikId == null) {
            throw new IllegalArgumentException("Korisnik id cannot be null");
        }
        this.korisnikRepository.updateActiveStatus(korisnikId, newStatus);
    }
}
