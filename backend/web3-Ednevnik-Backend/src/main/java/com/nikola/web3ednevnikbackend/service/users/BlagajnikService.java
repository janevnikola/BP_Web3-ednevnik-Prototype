package com.nikola.web3ednevnikbackend.service.users;

import com.nikola.web3ednevnikbackend.dto.users.BlagajnikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.BlagajnikResponseDTO;
import java.util.List;
import java.util.UUID;

public interface BlagajnikService {

    List<BlagajnikResponseDTO> listAllActiveBlagajnici();
    BlagajnikResponseDTO getBlagajnikById(UUID id);
    BlagajnikResponseDTO createBlagajnik(BlagajnikRequestDTO blagajnikRequestDTO);
    void removeBlagajnikRoleAndKeepHisRecord(UUID id);

    void toggleActiveStatus(UUID id);

    List<BlagajnikResponseDTO> listAllBlagajnici();

    Boolean checkMetamuskAddress(UUID blagajnikId, String normalized);
}
