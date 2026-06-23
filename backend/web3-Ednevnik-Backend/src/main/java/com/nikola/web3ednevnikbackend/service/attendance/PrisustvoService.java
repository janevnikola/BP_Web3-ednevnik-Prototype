package com.nikola.web3ednevnikbackend.service.attendance;

import com.nikola.web3ednevnikbackend.dto.attendance.*;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedRequestDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedResponseDTO;

import java.util.List;
import java.util.UUID;

public interface PrisustvoService {
    List<PrisustvoResponseDTO> getAllPrisustva();

    PrisustvoResponseDTO getPrisustvoById(UUID id);

    PrisustvoResponseDTO createPrisustvo(PrisustvoRequestDTO prisustvoRequestDTO);

    List<PrisustvoDetalDTO> getDetailedPrisustvo(UUID ucenikId);
}
