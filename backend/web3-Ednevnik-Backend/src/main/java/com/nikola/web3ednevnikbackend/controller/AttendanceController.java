package com.nikola.web3ednevnikbackend.controller;

import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoRequestDTO;
import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoResponseDTO;

import com.nikola.web3ednevnikbackend.service.attendance.PrisustvoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController

@RequestMapping("/api/prisustvo")
public class AttendanceController {
    private final PrisustvoService prisustvoService;

    public AttendanceController(PrisustvoService prisustvoService) {
        this.prisustvoService = prisustvoService;
    }

    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL','DIREKTOR_ADMIN', 'PREDMETEN_NASTAVNIK', 'RODITEL')")
    @GetMapping
    public ResponseEntity<List<PrisustvoResponseDTO>> getAllPrisustva(){
        List<PrisustvoResponseDTO> prisustva =this.prisustvoService.getAllPrisustva();
        return new  ResponseEntity<>(prisustva, HttpStatus.OK);
    }
    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL','DIREKTOR_ADMIN', 'PREDMETEN_NASTAVNIK', 'RODITEL')")
    @GetMapping("/{id}")
    public ResponseEntity<PrisustvoResponseDTO> getPrisustvoById(@PathVariable UUID id){
        PrisustvoResponseDTO prisustvo = this.prisustvoService.getPrisustvoById(id);
        return new  ResponseEntity<>(prisustvo, HttpStatus.OK);
    }

    //    POST   /api/attendance
    @PreAuthorize("hasAnyRole('KLASEN_RAKOVODITEL', 'PREDMETEN_NASTAVNIK')")
    @PostMapping
    public ResponseEntity<PrisustvoResponseDTO> createPrisustvo(@Valid @RequestBody PrisustvoRequestDTO prisustvoRequestDTO) {

        return new ResponseEntity<>( this.prisustvoService.createPrisustvo(prisustvoRequestDTO), HttpStatus.CREATED);
    }

}
