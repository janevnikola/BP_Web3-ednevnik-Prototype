package com.nikola.web3ednevnikbackend.service.users;

import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelResponseDTO;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

public interface Klasen_RakovoditelService {
    List<KlasenRakovoditelResponseDTO> listAllActiveKlasen_Rakovoditel();
    KlasenRakovoditelResponseDTO findKlasen_RakovoditelById( UUID id);
    KlasenRakovoditelResponseDTO createKlasenRakovoditel(KlasenRakovoditelRequestDTO klasenRakovoditelRequestDTO);
    List<KlasenRakovoditelResponseDTO> listAllKlasen_Rakovoditel();
    void removeKlasenRakovoditelRoleAndKeepHisRecord(UUID id);

    void addKlasenRakovoditelToAClass(UUID classId, @NotNull(message = "KlasenRakovoditel id is required") UUID klasenRakovoditelId);

    void toggleActiveStatus(UUID id);
}
