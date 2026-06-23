package com.nikola.web3ednevnikbackend.dto.schedules.mappers;

import com.nikola.web3ednevnikbackend.dto.schedules.RasporedRequestDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedResponseDTO;
import com.nikola.web3ednevnikbackend.model.enums.TipRaspored;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.Raspored;
import org.springframework.stereotype.Component;

@Component
public class RasporedMapper {
    public Raspored toEntity(RasporedRequestDTO dto) {
        Raspored raspored = new Raspored();
        raspored.setNaslov(dto.getNaslov());
        raspored.setTipRaspored(TipRaspored.valueOf(dto.getTipRaspored()));
        raspored.setActive(true);
        return raspored;
    }

    // ENTITY -> DTO
    public RasporedResponseDTO toResponseDTO(Raspored raspored) {
        return new RasporedResponseDTO(
                raspored.getId(),
                raspored.getNaslov(),
                raspored.getTipRaspored().name(),
                raspored.getIzgotvenOd().getId(),
                raspored.getActive()
        );
    }
}
