package com.nikola.web3ednevnikbackend.service.schedulesAndClasses;

import com.nikola.web3ednevnikbackend.dto.schedules.RasporedRequestDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedResponseDTO;
import java.util.List;
import java.util.UUID;

public interface RasporedService {
    List<RasporedResponseDTO> getAllRasporedi();
    RasporedResponseDTO getRasporedById(UUID id);
    RasporedResponseDTO createRaspored(RasporedRequestDTO rasporedRequestDTO);

    void deleteRasporedButKeepHisRecords(UUID id);
}
