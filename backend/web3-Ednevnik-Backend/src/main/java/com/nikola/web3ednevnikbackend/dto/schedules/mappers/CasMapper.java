package com.nikola.web3ednevnikbackend.dto.schedules.mappers;

import com.nikola.web3ednevnikbackend.dto.schedules.CasRequestDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.Cas;
import org.springframework.stereotype.Component;

@Component
public class CasMapper {
    public Cas toEntity(CasRequestDTO dto) {
        Cas cas = new Cas();
        cas.setIme(dto.getIme());
        cas.setReden_cas(dto.getReden_cas());
        cas.setPredmet_Id(dto.getPredmet_Id());
        cas.setDenVo_Nedelata(dto.getDenVo_Nedelata());
        cas.setActive(true);
        return cas;
    }

    public CasResponseDTO toResponseDTO(Cas cas) {
        return new CasResponseDTO(
                cas.getId(),
                cas.getIme(),
                cas.getReden_cas(),
                cas.getPredmet_Id(),
                cas.getActive(),
                cas.getDenVo_Nedelata()
        );
    }
}
