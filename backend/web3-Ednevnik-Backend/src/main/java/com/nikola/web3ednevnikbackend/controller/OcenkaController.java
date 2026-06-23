package com.nikola.web3ednevnikbackend.controller;



import com.nikola.web3ednevnikbackend.dto.gradingSystem.FullUsnaOcenkaResponseDTO;

import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.FullListKrajnaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.repository.gradingSystemRepository.FullPismenaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.service.grades.OcenkaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ocenka")
public class OcenkaController {
    private final OcenkaService ocenkaService;

    public OcenkaController(OcenkaService ocenkaService) {
        this.ocenkaService = ocenkaService;
    }

    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL','DIREKTOR_ADMIN', 'PREDMETEN_NASTAVNIK')")
    @GetMapping("/usnaOcenka")
    public ResponseEntity<List<FullUsnaOcenkaResponseDTO>> getAllUsnaOcenka(){

        List<FullUsnaOcenkaResponseDTO> usniOcenki = this.ocenkaService.getAllUsniOcenki();
        return new ResponseEntity<>(usniOcenki, HttpStatus.OK);
    }
    @GetMapping("/pismenaOcenka")
    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL','DIREKTOR_ADMIN', 'PREDMETEN_NASTAVNIK')")
    public ResponseEntity<List<FullPismenaOcenkaResponseDTO>> getAllPismenaOcenka(){

        List<FullPismenaOcenkaResponseDTO> pismeniOcenki = this.ocenkaService.getAllPismeniOcenki();
        return new ResponseEntity<>(pismeniOcenki, HttpStatus.OK);
    }
    @GetMapping("/krajnaOcenka")
    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL','DIREKTOR_ADMIN', 'PREDMETEN_NASTAVNIK')")
    public ResponseEntity<List<FullListKrajnaOcenkaResponseDTO>> getAllKrajniOcenki(){

        List<FullListKrajnaOcenkaResponseDTO> krajniOcenki = this.ocenkaService.getAllKrajniOcenki();
        return new ResponseEntity<>(krajniOcenki, HttpStatus.OK);
    }






}
