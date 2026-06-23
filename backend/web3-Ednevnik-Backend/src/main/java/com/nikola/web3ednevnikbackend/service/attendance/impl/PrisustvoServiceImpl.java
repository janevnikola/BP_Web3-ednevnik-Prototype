package com.nikola.web3ednevnikbackend.service.attendance.impl;

import com.nikola.web3ednevnikbackend.dto.attendance.*;
import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.UcenikResponseDTO;
import com.nikola.web3ednevnikbackend.repository.attendanceRepository.PrisustvoRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.UcenikRepository;
import com.nikola.web3ednevnikbackend.service.attendance.PrisustvoService;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.CasService;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.KlasService;
import com.nikola.web3ednevnikbackend.service.users.NastavnikService;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PrisustvoServiceImpl implements PrisustvoService {
    private final PrisustvoRepository prisustvoRepository;
    private final NastavnikService nastavnikService;

    private final KlasService klasService;
    private final CasService casService;
    private final UcenikRepository ucenikRepository;

    public PrisustvoServiceImpl(PrisustvoRepository prisustvoRepository, NastavnikService nastavnikService, UcenikRepository ucenikRepository, KlasService klasService, CasService casService, UcenikRepository ucenikRepository1) {
        this.prisustvoRepository = prisustvoRepository;
        this.nastavnikService = nastavnikService;


        this.klasService = klasService;
        this.casService = casService;
        this.ucenikRepository = ucenikRepository1;

    }

    @Override
    public List<PrisustvoResponseDTO> getAllPrisustva() {
        return this.prisustvoRepository.findAllPrisustva();
    }

    @Override
    public List<PrisustvoDetalDTO> getDetailedPrisustvo(UUID ucenikId) {
        List<Object[]> rows = prisustvoRepository.findDetailedNative(ucenikId);

        return rows.stream().map(row -> new PrisustvoDetalDTO(
                (UUID) row[0],
                ((LocalDate) row[1]),
                (String) row[2],
                (String) row[3],

                new NastavnikResponseDTO(
                        (UUID) row[4],
                        (String) row[5],
                        (String) row[6],
                        (String) row[7],
                        (String) row[8],
                        (String) row[9],
                        (UUID) row[10],
                        (Boolean) row[11]
                ),

                new CasResponseDTO(
                        (UUID) row[12],
                        (String) row[13],
                        (Integer) row[14],
                        (UUID) row[15],
                        (Boolean) row[16],
                        (String) row[17]
                )
        )).collect(Collectors.toList());
    }

    @Override
    public PrisustvoResponseDTO getPrisustvoById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("Id cant be null");
        }
        return this.prisustvoRepository.findPrisustvoById(id);
    }

    @Override
    public PrisustvoResponseDTO createPrisustvo(PrisustvoRequestDTO prisustvoRequestDTO) {
        if (prisustvoRequestDTO.getDatum() == null ||
                prisustvoRequestDTO.getStatus() == null ||
                prisustvoRequestDTO.getZabeleska() == null ||
                prisustvoRequestDTO.getEvidentiranoOdId() == null ||
                prisustvoRequestDTO.getSeOdnesuvaNaUcenikotId() == null ||
                prisustvoRequestDTO.getZaCasotId() == null
        ) {
            throw new IllegalArgumentException("Invalid prisustvo data");
        }
        nastavnikService.getNastavnikById(prisustvoRequestDTO.getEvidentiranoOdId());
        ucenikRepository.findUcenikById(prisustvoRequestDTO.getSeOdnesuvaNaUcenikotId());
        casService.getCasById(prisustvoRequestDTO.getZaCasotId());
        prisustvoRepository.createPrisustvo(
                prisustvoRequestDTO.getDatum(),
                prisustvoRequestDTO.getStatus(),
                prisustvoRequestDTO.getZabeleska(),
                prisustvoRequestDTO.getEvidentiranoOdId(),
                prisustvoRequestDTO.getSeOdnesuvaNaUcenikotId(),
                prisustvoRequestDTO.getZaCasotId()
        );
        UUID prisustvoId = prisustvoRepository.findPrisustvoByParams(
                prisustvoRequestDTO.getDatum(),
                prisustvoRequestDTO.getStatus(),
                prisustvoRequestDTO.getZabeleska(),
                prisustvoRequestDTO.getEvidentiranoOdId(),
                prisustvoRequestDTO.getSeOdnesuvaNaUcenikotId(),
                prisustvoRequestDTO.getZaCasotId()
        );
        if (prisustvoId == null) {
            throw new RuntimeException("Could not retrieve Prisustvo ID after insert.");
        }
        return new PrisustvoResponseDTO(
                prisustvoId,
                prisustvoRequestDTO.getDatum(),
                prisustvoRequestDTO.getStatus(),
                prisustvoRequestDTO.getZabeleska(),
                prisustvoRequestDTO.getEvidentiranoOdId(),
                prisustvoRequestDTO.getSeOdnesuvaNaUcenikotId(),
                prisustvoRequestDTO.getZaCasotId()
        );
    }


}
