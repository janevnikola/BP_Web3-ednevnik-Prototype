package com.nikola.web3ednevnikbackend.service.users;

import com.nikola.web3ednevnikbackend.dto.users.RoditelRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.RoditelResponseDTO;
import java.util.List;
import java.util.UUID;

public interface RoditelService {
    List<RoditelResponseDTO> listAllActiveRoditeli();
    RoditelResponseDTO getRoditelById(UUID id);
    RoditelResponseDTO createRoditel(RoditelRequestDTO roditelRequestDTO);

    void deleteRoditelRoleButKeepHisRecords(UUID id);
    List<RoditelResponseDTO> listAllRoditeli();
    void toggleActiveStatus(UUID id);

    void updateMetamuskAddress(UUID roditelId,String normalizedAddress);
     void unlinkMetamuskAddress(UUID roditelId);
}
