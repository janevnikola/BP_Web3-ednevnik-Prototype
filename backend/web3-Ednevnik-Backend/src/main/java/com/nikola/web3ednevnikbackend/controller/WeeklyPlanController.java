package com.nikola.web3ednevnikbackend.controller;


import com.nikola.web3ednevnikbackend.dto.weeklyplans.*;
import com.nikola.web3ednevnikbackend.service.weeklyPlansAndActivities.AktivnostZa_NedelenPlanService;
import com.nikola.web3ednevnikbackend.service.weeklyPlansAndActivities.NedelenPlanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class WeeklyPlanController {
    private final NedelenPlanService nedelenPlanService;
    private final AktivnostZa_NedelenPlanService aktivnostZaNedelenPlanService;

    public WeeklyPlanController(NedelenPlanService nedelenPlanService, AktivnostZa_NedelenPlanService aktivnostZaNedelenPlanService) {
        this.nedelenPlanService = nedelenPlanService;
        this.aktivnostZaNedelenPlanService = aktivnostZaNedelenPlanService;
    }

    // GET /api/nedelenPlan
    @GetMapping("/api/nedelenPlan")
    @PreAuthorize("hasAnyRole('DIREKTOR_ADMIN', 'KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK')")
    public ResponseEntity<List<NedelenPlanResponseDTO>> getAllNedelniPlanovi(){
        List<NedelenPlanResponseDTO> nedelniPlanovi =this.nedelenPlanService.getAllNedelniPlanovi();
        return new  ResponseEntity<>(nedelniPlanovi, HttpStatus.OK);
    }

    //    POST   /api/nedelenPlan
    @PostMapping("/api/nedelenPlan")
    @PreAuthorize("hasRole('DIREKTOR_ADMIN')")
    public ResponseEntity<NedelenPlanResponseDTO> createNedelenPlan(@Valid @RequestBody NedelenPlanRequestDTO nedelenPlanRequestDTO) {

        return new ResponseEntity<>( this.nedelenPlanService.createNedelenPlan(nedelenPlanRequestDTO), HttpStatus.CREATED);
    }

    //    GET    /api/nedelenPlan/{id}

    @GetMapping("/api/nedelenPlan/{id}")
    @PreAuthorize("hasAnyRole('DIREKTOR_ADMIN', 'KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK')")
    public ResponseEntity <NedelenPlanResponseDTO> getNedelenPlanById(@PathVariable UUID id) {
        NedelenPlanResponseDTO nedelenPlan = this.nedelenPlanService.getNedelenPlanById(id);
        return new  ResponseEntity<>(nedelenPlan, HttpStatus.OK);
    }

    //    GET    /api/nedelenPlan/{id}/aktivnosti
    @GetMapping("/api/nedelenPlan/{id}/aktivnosti")
    @PreAuthorize("hasAnyRole('DIREKTOR_ADMIN', 'KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK', 'RODITEL')")
    public ResponseEntity <List<AktivnostZaNedelenPlanResponseDTO>> getAktivnostiZaNedelenPlan(@PathVariable UUID id) {
        List<AktivnostZaNedelenPlanResponseDTO> aktivnosti =
                this.nedelenPlanService.getAktivnostiZaNedelenPlan(id);
        return new  ResponseEntity<>(aktivnosti, HttpStatus.OK);
    }

    //    POST    /api/nedelenPlan/{id}/aktivnosti
    @PostMapping("/api/nedelenPlan/{id}/aktivnosti")
    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK')") //implement also for predmeten nastavnik
    public ResponseEntity <AktivnostZaNedelenPlanResponseDTO> addNedelniAktivnostiVoNedelenPlan(@PathVariable("id") UUID nedelenPlanId, @Valid @RequestBody AddNedelniAktivnostiVoNedelenPlanRequestDTO addNedelniAktivnostiVoNedelenPlanRequestDTO){

        this.aktivnostZaNedelenPlanService.addAktivnostZaNedelenPlanToNedelenPlan(nedelenPlanId, addNedelniAktivnostiVoNedelenPlanRequestDTO.getAktivnostZaNedelenPlanId());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/api/nedelnaAktivnost")
    @PreAuthorize("hasAnyRole('DIREKTOR_ADMIN', 'KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK')")
    public ResponseEntity<List<AktivnostZaNedelenPlanResponseDTO>> getAllAktivnostZaNedelenPlan(){
        List<AktivnostZaNedelenPlanResponseDTO> aktivnostiZaNedelenPlan = this.aktivnostZaNedelenPlanService.getAllAktivnostiZa_NedelenPlan();
        return new  ResponseEntity<>(aktivnostiZaNedelenPlan, HttpStatus.OK);
    }

    @GetMapping("/api/nedelnaAktivnost/{id}")
    @PreAuthorize("hasAnyRole('DIREKTOR_ADMIN', 'KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK')")
    public ResponseEntity<AktivnostZaNedelenPlanResponseDTO> getAktivnostZaNedelenPlanById(@PathVariable UUID id) {
        AktivnostZaNedelenPlanResponseDTO aktivnostZaNedelenPlan = this.aktivnostZaNedelenPlanService.getAktivnostZaNedelenPlanById(id);
        return new  ResponseEntity<>(aktivnostZaNedelenPlan, HttpStatus.OK);
    }

    @PostMapping("/api/nedelnaAktivnost")
    @PreAuthorize("hasAnyRole('DIREKTOR_ADMIN', 'KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK')")
    public ResponseEntity<AktivnostZaNedelenPlanResponseDTO> createAktivnostZaNedelenPlan(@Valid @RequestBody AktivnostZaNedelenPlanRequestDTO aktivnostZaNedelenPlanRequestDTO) {

        return new ResponseEntity<>( this.aktivnostZaNedelenPlanService.createAktivnostZa_NedelenPlan(aktivnostZaNedelenPlanRequestDTO), HttpStatus.CREATED);
    }



}
