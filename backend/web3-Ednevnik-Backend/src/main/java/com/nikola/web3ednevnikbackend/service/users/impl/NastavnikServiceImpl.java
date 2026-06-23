package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.users.*;
import com.nikola.web3ednevnikbackend.repository.usersRepository.NastavnikRepository;
import com.nikola.web3ednevnikbackend.service.users.Direktor_AdminService;
import com.nikola.web3ednevnikbackend.service.users.KorisnikService;
import com.nikola.web3ednevnikbackend.service.users.NastavnikService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class NastavnikServiceImpl implements NastavnikService {
    private final NastavnikRepository nastavnikRepository;
    private final Direktor_AdminService direktorAdminService;
    private final KorisnikService korisnikService;
    private final PasswordEncoder passwordEncoder;

    public NastavnikServiceImpl(NastavnikRepository nastavnikRepository, Direktor_AdminService direktorAdminService, KorisnikService korisnikService, PasswordEncoder passwordEncoder) {
        this.nastavnikRepository = nastavnikRepository;
        this.direktorAdminService = direktorAdminService;
        this.korisnikService = korisnikService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<NastavnikResponseDTO> listAllActiveNastavnici() {
        return this.nastavnikRepository.findAllActiveNastavnici();
    }
    @Override
    public List<NastavnikResponseDTO> listAllNastavnici() {
        return this.nastavnikRepository.findAllNastavnici();
    }

    @Override
    public NastavnikResponseDTO getNastavnikById(UUID id) {
        return this.nastavnikRepository.findNastavnikById(id);
    }

    @Override
    public NastavnikResponseDTO createNastavnik(NastavnikRequestDTO dto) {

        if (dto.getE_posta() == null || dto.getE_posta().isEmpty() ||
                dto.getLozinka() == null || dto.getLozinka().isEmpty() ||
                dto.getIme() == null || dto.getIme().isEmpty() ||
                dto.getPrezime() == null || dto.getPrezime().isEmpty() ||
                dto.getPol() == null || dto.getPol().isEmpty() ||
                dto.getAdresa() == null || dto.getAdresa().isEmpty() ||
                dto.getKreiranOdId() == null) {

            throw new IllegalArgumentException("Invalid nastavnik data");
        }


        String encodedPass = passwordEncoder.encode( dto.getLozinka());


        direktorAdminService.getDirektorAdminById(dto.getKreiranOdId());
        KorisnikRequestDTO korisnikDto = new KorisnikRequestDTO(
                dto.getE_posta(),
                encodedPass,
                dto.getIme(),
                dto.getPrezime(),
                dto.getPol(),
                dto.getAdresa(),
                dto.getKreiranOdId()
        );

        KorisnikResponseDTO korisnik = korisnikService.createKorisnik(korisnikDto);

        UUID korisnikId = korisnik.getId();

        this.nastavnikRepository.createNastavnik(korisnikId, true);

        NastavnikResponseDTO nastavnikResponseDTO = this.getNastavnikById(korisnikId);
        return nastavnikResponseDTO;

    }

    @Override
    public void removeNastavnikRoleAndKeepHisRecord(UUID id) {
        if (id == null){
            throw new IllegalArgumentException("invalid Nastavnik id");
        }
       NastavnikResponseDTO nastavnikResponseDTO =  this.getNastavnikById(id);
        if(nastavnikResponseDTO == null){
            throw new IllegalArgumentException("Nastavnik ne postoi");
        }
        if(!nastavnikResponseDTO.getActive()){
            throw new IllegalArgumentException("Nastavnikot ne e aktiven");
        }
        this.nastavnikRepository.deleteNastavnikByIdButKeepHisRecord(id);
        this.korisnikService.deleteKorisnikButKeepHisRecord(id);
    }

    @Override
    public void toggleActiveStatus(UUID nastavnikId) {
        if (nastavnikId == null) {
            throw new IllegalArgumentException("Ucenik id cannot be null");
        }

        Boolean nastavnikStatus = nastavnikRepository.findActiveStatus(nastavnikId);
        if(nastavnikStatus == null) {
            throw new IllegalArgumentException("Ucenikot ne postoi");
        }
        Boolean newStatus = !nastavnikStatus;
        this.nastavnikRepository.updateActiveStatus(nastavnikId, newStatus);
        this.korisnikService.updateActiveStatus(nastavnikId, newStatus);
    }
}