package com.nikola.web3ednevnikbackend.controller;

import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieRequestDTO;
import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieResponseDTO;

import com.nikola.web3ednevnikbackend.service.annoucements.SoopstenieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/soopstenie")
public class AnnouncementController {
    private final SoopstenieService soopstenieService;

    public AnnouncementController(SoopstenieService soopstenieService) {
        this.soopstenieService = soopstenieService;
    }

    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL','DIREKTOR_ADMIN', 'PREDMETEN_NASTAVNIK', 'RODITEL')")
    @GetMapping
    public ResponseEntity<List<SoopstenieResponseDTO>> getAllSoopstenija(){
        List<SoopstenieResponseDTO> soopstenija =this.soopstenieService.getAllSoopstenija();
        return new  ResponseEntity<>(soopstenija, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity <SoopstenieResponseDTO> getSoopstenieById(@PathVariable("id") UUID id){
        SoopstenieResponseDTO soopstenieResponseDTO =this.soopstenieService.getSoopstenieById(id);
        return new  ResponseEntity<>(soopstenieResponseDTO, HttpStatus.OK);
    }
    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK')")
    @PostMapping
    public ResponseEntity <Void> createSoopstenie(@Valid @RequestBody SoopstenieRequestDTO soopstenieRequestDTO){
        this.soopstenieService.createSoopstenie(soopstenieRequestDTO);
        return new  ResponseEntity<>(HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL','DIREKTOR_ADMIN', 'PREDMETEN_NASTAVNIK')")
    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deleteSoopstenie(@PathVariable("id") UUID id){
        this.soopstenieService.deleteSoopstenie(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
