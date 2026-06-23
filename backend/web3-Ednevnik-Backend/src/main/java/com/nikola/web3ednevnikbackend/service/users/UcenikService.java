package com.nikola.web3ednevnikbackend.service.users;

import com.nikola.web3ednevnikbackend.dto.attendance.FullPrisustvoZaUcenikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoResponseDTO;
import com.nikola.web3ednevnikbackend.dto.ucenikRezultati.UcenikWithFullOcenkiResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.UcenikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.UcenikResponseDTO;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;

public interface UcenikService {
    List<UcenikResponseDTO> listAllActiveUcenici();
    UcenikResponseDTO getUcenikById(UUID id);
    UcenikResponseDTO createUcenik(UcenikRequestDTO ucenikRequestDTO);

    void deleteUcenikRoleButKeepHisRecords(UUID id);
    void addStudentInKlas(UUID classId, @Valid UUID ucenikId );

    FullPrisustvoZaUcenikResponseDTO getAllPrisustvaZaUcenikId(UUID id);
    List<UcenikResponseDTO> listAllUcenici();

    UcenikWithFullOcenkiResponseDTO getAllOcenkiZaUcenikId(UUID id);

    void toggleActiveStatus(UUID id);

    List<UcenikResponseDTO> getStudentByParent(UUID parentId);
}
