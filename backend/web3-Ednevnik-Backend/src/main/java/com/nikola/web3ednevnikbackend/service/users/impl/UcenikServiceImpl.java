package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.attendance.FullPrisustvoZaUcenikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoDetalDTO;
import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoResponseDTO;
import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.gradingSystem.FullUsnaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.ucenikRezultati.*;
import com.nikola.web3ednevnikbackend.dto.users.*;
import com.nikola.web3ednevnikbackend.repository.attendanceRepository.PrisustvoRepository;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.FullListKrajnaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.FullPismenaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.OcenkaRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.KlasRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.UcenikRepository;
import com.nikola.web3ednevnikbackend.service.attendance.PrisustvoService;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.KlasService;
import com.nikola.web3ednevnikbackend.service.users.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UcenikServiceImpl implements UcenikService {
    private final UcenikRepository ucenikRepository;
    private final KorisnikService korisnikService;
    private final Direktor_AdminService direktorAdminService;
    private final RoditelService roditelService;
    private final KlasService klasService;
    private final KlasRepository klasRepository;
    private final PrisustvoService prisustvoService;
    private final OcenkaRepository ocenkaRepository;
    private final NastavnikService nastavnikService;

    public UcenikServiceImpl(UcenikRepository ucenikRepository, KorisnikService korisnikService, Direktor_AdminService direktorAdminService, RoditelService roditelService, KlasService klasService, KlasRepository klasRepository, PrisustvoService prisustvoService, OcenkaRepository ocenkaRepository, NastavnikService nastavnikService) {
        this.ucenikRepository = ucenikRepository;
        this.korisnikService = korisnikService;
        this.direktorAdminService = direktorAdminService;
        this.roditelService = roditelService;
        this.klasService = klasService;
        this.klasRepository = klasRepository;
        this.prisustvoService = prisustvoService;


        this.ocenkaRepository = ocenkaRepository;
        this.nastavnikService = nastavnikService;
    }

    @Override
    public List<UcenikResponseDTO> listAllActiveUcenici() {
        return this.ucenikRepository.findAllActiveUcenici();
    }
    @Override
    public List<UcenikResponseDTO> listAllUcenici() {
        return this.ucenikRepository.findAllUcenici();
    }

    @Override
    public UcenikResponseDTO getUcenikById(UUID id) {
        return this.ucenikRepository.findUcenikById(id);
    }

    @Override
    public UcenikResponseDTO createUcenik(UcenikRequestDTO ucenikRequestDTO) {
        roditelService.getRoditelById(ucenikRequestDTO.getStaratelId());

        direktorAdminService.getDirektorAdminById(ucenikRequestDTO.getKreiranOdId());

        KorisnikRequestDTO korisnikRequestDTO = new KorisnikRequestDTO(
                ucenikRequestDTO.getE_posta(),
                ucenikRequestDTO.getLozinka(),
                ucenikRequestDTO.getIme(),
                ucenikRequestDTO.getPrezime(),
                ucenikRequestDTO.getPol(),
                ucenikRequestDTO.getAdresa(),
                ucenikRequestDTO.getKreiranOdId()
        );

        KorisnikResponseDTO korisnik = this.korisnikService.createKorisnik(korisnikRequestDTO);
        UUID korisnikId = korisnik.getId();

        if (korisnikId == null) {
            throw new RuntimeException("Could not retrieve Korisnik ID after insert.");
        }

        ucenikRepository.createUcenik(
                korisnikId,
                ucenikRequestDTO.getMestoNaRagjanje(),
                ucenikRequestDTO.getMobilenTelefon(),
                ucenikRequestDTO.getDatumNaRagjanje(),
                ucenikRequestDTO.getStaratelId(),

                true
        );
        UcenikResponseDTO ucenikResponseDTO = this.getUcenikById(korisnikId);
        return ucenikResponseDTO;


    }

    @Override
    public void deleteUcenikRoleButKeepHisRecords(UUID id) {
        if(id == null){
            throw new IllegalArgumentException("id is null");
        }
        UcenikResponseDTO ucenikResponseDTO = this.ucenikRepository.findUcenikById(id);
        if(ucenikResponseDTO == null) {
            throw new IllegalArgumentException("Ucenikot ne postoi vo sistemot");
        }
        if(!ucenikResponseDTO.getActive()){
           throw new IllegalArgumentException("Ucenik e not active");
        }
        this.ucenikRepository.removeUcenikRoleButKeepHisRecords(id);
        this.korisnikService.deleteKorisnikButKeepHisRecord(id);

    }

    @Override
    public void addStudentInKlas(UUID classId, UUID ucenikId) {
        if (classId == null || ucenikId == null) {
            throw new IllegalArgumentException("Class id  and ucenik id is required");
        }
        KlasResponseDTO klas = klasRepository.findKlasById(classId);


        if (!klas.getActive()) {
            throw new IllegalStateException("Class not found or inactive");
        }

        UcenikResponseDTO ucenikResponseDTO = ucenikRepository.findUcenikById(ucenikId);

        if(ucenikResponseDTO == null){
            throw new IllegalArgumentException("Ucenikot not found");

        }

        if (ucenikResponseDTO.getUciVoKlasId() != null &&
                ucenikResponseDTO.getUciVoKlasId().equals(classId)) {

            throw new IllegalStateException("Student is already in this class");
        }

        ucenikRepository.updateStudentClass(ucenikId, classId);
    }


    @Override
    public FullPrisustvoZaUcenikResponseDTO getAllPrisustvaZaUcenikId(UUID ucenikId) {
        UcenikResponseDTO ucenik = ucenikRepository.findUcenikById(ucenikId);
        if (ucenik == null || !ucenik.getActive()) {
            throw new RuntimeException("Ученикот не е пронајден или е неактивен");
        }


        List<PrisustvoDetalDTO> prisustvaZaUcenik = this.prisustvoService.getDetailedPrisustvo(ucenikId);

        return new FullPrisustvoZaUcenikResponseDTO(
                ucenik.getId(),
                ucenik.getIme(),
                ucenik.getPrezime(),
                ucenik.getUciVoKlasId(),
                prisustvaZaUcenik
        );
    }

    @Override
    public UcenikWithFullOcenkiResponseDTO getAllOcenkiZaUcenikId(UUID ucenikId) {

        if (ucenikId == null) {
            throw new IllegalArgumentException("Ucenik id is null");
        }
        List<FullUsnaOcenkaResponseDTO> usni =
                ocenkaRepository.findUsniZaUcenik(ucenikId);

        List<FullPismenaOcenkaResponseDTO> pismeni =
                ocenkaRepository.findPismeniZaUcenik(ucenikId);

        List<FullListKrajnaOcenkaResponseDTO> krajni =
                ocenkaRepository.findKrajniZaUcenik(ucenikId);
        Map<UUID, PredmetRezultatDTO> rezultatMap = new LinkedHashMap<>();

        for (FullUsnaOcenkaResponseDTO usna : usni) {

            rezultatMap.putIfAbsent(
                    usna.getEZaPredmetot_Id(),
                    new PredmetRezultatDTO(
                            usna.getEZaPredmetot_Id(),
                            usna.getPredmetIme(),
                            new ArrayList<>(),
                            new ArrayList<>(),
                            new ArrayList<>()
                    )
            );
            rezultatMap.get(usna.getEZaPredmetot_Id())
                    .getUsniOcenki()
                    .add(usna);

        }
        for (FullPismenaOcenkaResponseDTO pismena : pismeni) {

            rezultatMap.putIfAbsent(
                    pismena.getEZaPredmetot_Id(),
                    new PredmetRezultatDTO(
                            pismena.getEZaPredmetot_Id(),
                            pismena.getPredmetIme(),
                            new ArrayList<>(),
                            new ArrayList<>(),
                            new ArrayList<>()
                    )
            );

            rezultatMap.get(pismena.getEZaPredmetot_Id())
                    .getPismeniOcenki()
                    .add(pismena);
        }
        for (FullListKrajnaOcenkaResponseDTO krajna : krajni) {

            rezultatMap.putIfAbsent(
                    krajna.getEZaPredmetot_Id(),
                    new PredmetRezultatDTO(
                            krajna.getEZaPredmetot_Id(),
                            krajna.getPredmetIme(),
                            new ArrayList<>(),
                            new ArrayList<>(),
                            new ArrayList<>()
                    )
            );
            rezultatMap.get(krajna.getEZaPredmetot_Id())
                    .getKrajniOcenki()
                    .add(krajna);
        }
        UcenikResponseDTO ucenik = this.getUcenikById(ucenikId);
        return new UcenikWithFullOcenkiResponseDTO(
                ucenikId,
                ucenik.getIme(),
                ucenik.getPrezime(),
                new ArrayList<>(rezultatMap.values())
        );

    }

    @Override
    public void toggleActiveStatus(UUID ucenikId) {
        if (ucenikId == null) {
            throw new IllegalArgumentException("Ucenik id cannot be null");
        }

        Boolean ucenikStatus = ucenikRepository.findActiveStatus(ucenikId);
        if(ucenikStatus == null) {
            throw new IllegalArgumentException("Ucenikot ne postoi");
        }
        Boolean newStatus = !ucenikStatus;
       this.ucenikRepository.updateActiveStatus(ucenikId, newStatus);
       this.korisnikService.updateActiveStatus(ucenikId, newStatus);
    }

    @Override
    public List<UcenikResponseDTO> getStudentByParent(UUID parentId) {
        if(parentId == null){
            throw new IllegalArgumentException("Parent id cannot be null");
        }
        List<UcenikResponseDTO> ucenici =  this.ucenikRepository.getUcenikByParentId(parentId);
       if(ucenici.isEmpty()){
           throw new IllegalArgumentException("ne postojat ucenici za ovoj ucenik");
       }
        return ucenici;
    }
}
