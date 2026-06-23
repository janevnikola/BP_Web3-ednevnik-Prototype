package com.nikola.web3ednevnikbackend.dto.attendance.mappers;

import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoRequestDTO;
import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoResponseDTO;
import com.nikola.web3ednevnikbackend.model.attendance.Prisustvo;
import com.nikola.web3ednevnikbackend.model.enums.PrisustvoStatus;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.Cas;
import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import com.nikola.web3ednevnikbackend.model.users.Ucenik;
import org.springframework.stereotype.Component;

@Component
public class PrisustvoMapper {
    public static Prisustvo toEntity(PrisustvoRequestDTO dto, Nastavnik nastavnik, Ucenik ucenik, Cas cas) {
        Prisustvo prisustvo = new Prisustvo();
        prisustvo.setDatum(dto.getDatum());
        prisustvo.setStatus(PrisustvoStatus.valueOf(dto.getStatus()));
        prisustvo.setZabeleska(dto.getZabeleska());

        prisustvo.setEvidentiranoOd(nastavnik);
        prisustvo.setSeOdnesuvaNaUcenikot(ucenik);
        prisustvo.setZaCasot(cas);

        return prisustvo;
    }

    public static PrisustvoResponseDTO toDTO(Prisustvo prisustvo) {
        return new PrisustvoResponseDTO(
                prisustvo.getId(),
                prisustvo.getDatum(),
                prisustvo.getStatus().name(),
                prisustvo.getZabeleska(),
                prisustvo.getEvidentiranoOd().getId(),
                prisustvo.getSeOdnesuvaNaUcenikot().getId(),
                prisustvo.getZaCasot().getId()
        );
    }
}
