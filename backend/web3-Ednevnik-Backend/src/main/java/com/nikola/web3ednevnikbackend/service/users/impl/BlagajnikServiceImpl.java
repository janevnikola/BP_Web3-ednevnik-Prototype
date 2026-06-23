package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.users.*;
import com.nikola.web3ednevnikbackend.repository.usersRepository.BlagajnikRepository;
import com.nikola.web3ednevnikbackend.service.users.BlagajnikService;
import com.nikola.web3ednevnikbackend.service.users.Direktor_AdminService;
import com.nikola.web3ednevnikbackend.service.users.KorisnikService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class BlagajnikServiceImpl implements BlagajnikService {
    private final BlagajnikRepository blagajnikRepository;
    private final KorisnikService korisnikService;
    private final Direktor_AdminService direktorAdminService;
    private final PasswordEncoder passwordEncoder;


    public BlagajnikServiceImpl(BlagajnikRepository blagajnikRepository, KorisnikService korisnikService, Direktor_AdminService direktorAdminService, PasswordEncoder passwordEncoder) {
        this.blagajnikRepository = blagajnikRepository;
        this.korisnikService = korisnikService;

        this.direktorAdminService = direktorAdminService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<BlagajnikResponseDTO> listAllActiveBlagajnici() {
        return this.blagajnikRepository.findAllActiveBlagajnici();
    }

    @Override
    public List<BlagajnikResponseDTO> listAllBlagajnici() {
        return this.blagajnikRepository.findAllBlagajnici();
    }

    @Override
    public Boolean checkMetamuskAddress(UUID blagajnikId, String normalized) {
        if(blagajnikId == null){
            throw new IllegalArgumentException("blagajnikId is null");
        }
        if(normalized == null || normalized.isEmpty()){
            throw new IllegalArgumentException("normalized is null or empty");
        }
        BlagajnikResponseDTO blagajnikResponseDTO = this.getBlagajnikById(blagajnikId);
        System.out.println("Normalized address: " + normalized);
        System.out.println("recovered: "+blagajnikResponseDTO.getMetamusk_adresa());
        return blagajnikResponseDTO.getMetamusk_adresa().equals(normalized);
    }

    @Override
    public BlagajnikResponseDTO getBlagajnikById(UUID id) {
        if(id==null){
            throw new IllegalArgumentException(" blagajnik id doesnt exist");
        }
        return this.blagajnikRepository.findBlagajnikById(id);
    }
    @Value("${wallet.receiver}")
    private String metamusk_adresa;
    @Override
    public BlagajnikResponseDTO createBlagajnik(BlagajnikRequestDTO blagajnikRequestDTO) {
        System.out.println("Пристигнат DTO: " + blagajnikRequestDTO);
       if(blagajnikRequestDTO.getE_posta() == null || blagajnikRequestDTO.getE_posta().isEmpty() ||
          blagajnikRequestDTO.getLozinka() == null || blagajnikRequestDTO.getLozinka().isEmpty() ||
               blagajnikRequestDTO.getIme() == null || blagajnikRequestDTO.getIme().isEmpty() ||
               blagajnikRequestDTO.getPrezime() == null || blagajnikRequestDTO.getPrezime().isEmpty() ||
                blagajnikRequestDTO.getPol() == null || blagajnikRequestDTO.getPol().isEmpty() ||
               blagajnikRequestDTO.getAdresa() == null || blagajnikRequestDTO.getAdresa().isEmpty() ||
               blagajnikRequestDTO.getKreiranOdId() == null
       ){
           throw new IllegalArgumentException("invalid blagajnik data");
       }
        String encodedPass = passwordEncoder.encode( blagajnikRequestDTO.getLozinka());

       this.direktorAdminService.getDirektorAdminById(blagajnikRequestDTO.getKreiranOdId());
        KorisnikRequestDTO korisnikDto = new KorisnikRequestDTO(
                blagajnikRequestDTO.getE_posta(),
                encodedPass,
                blagajnikRequestDTO.getIme(),
                blagajnikRequestDTO.getPrezime(),
                blagajnikRequestDTO.getPol(),
                blagajnikRequestDTO.getAdresa(),
                blagajnikRequestDTO.getKreiranOdId()
        );
        KorisnikResponseDTO korisnik = korisnikService.createKorisnik(korisnikDto);
        UUID korisnikId = korisnik.getId();


        this.blagajnikRepository.createBlagajnik(korisnikId,metamusk_adresa, true);

        BlagajnikResponseDTO blagajnikResponseDTO = this.getBlagajnikById(korisnikId);
       return blagajnikResponseDTO;

    }

    @Override
    public void removeBlagajnikRoleAndKeepHisRecord(UUID id) {
        if (id == null){
            throw new IllegalArgumentException("invalid blagajnik id");
        }
        BlagajnikResponseDTO blagajnikResponseDTO=this.getBlagajnikById(id); //dali postoi
        if(blagajnikResponseDTO == null){
            throw new IllegalArgumentException("Blagajnikot ne postoi");
        }
        if(!blagajnikResponseDTO.getActive()){
            throw new IllegalArgumentException("Blagajnikot ne e aktiven");
        }
        this.blagajnikRepository.deleteBlagajnikByIdButKeepHisRecord(id);
        this.korisnikService.deleteKorisnikButKeepHisRecord(id);
    }

    @Override
    public void toggleActiveStatus(UUID blagajnikId) {
        if (blagajnikId == null) {
            throw new IllegalArgumentException("Ucenik id cannot be null");
        }

        Boolean blagajnikStatus = blagajnikRepository.findActiveStatus(blagajnikId);
        if(blagajnikStatus == null) {
            throw new IllegalArgumentException("Ucenikot ne postoi");
        }
        Boolean newStatus = !blagajnikStatus;
        this.blagajnikRepository.updateActiveStatus(blagajnikId, newStatus);
        this.korisnikService.updateActiveStatus(blagajnikId, newStatus);
    }

}
