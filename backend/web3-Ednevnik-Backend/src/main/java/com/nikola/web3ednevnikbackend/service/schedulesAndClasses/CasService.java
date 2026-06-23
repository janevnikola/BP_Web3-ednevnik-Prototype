package com.nikola.web3ednevnikbackend.service.schedulesAndClasses;

import com.nikola.web3ednevnikbackend.dto.schedules.CasRequestDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedRequestDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedResponseDTO;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public interface CasService {
    List<CasResponseDTO> getAllCasovi();
    CasResponseDTO getCasById(UUID id);
    CasResponseDTO createCas(CasRequestDTO casRequestDTO);
    public List<CasResponseDTO> getCasoviInRaspored(UUID rasporedId);

    void addCasVoRaspored(UUID rasporedId, @NotNull(message = "KlasenRakovoditel id is required") UUID casId);


}
