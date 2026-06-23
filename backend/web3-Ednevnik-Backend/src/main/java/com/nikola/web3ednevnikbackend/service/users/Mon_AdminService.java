package com.nikola.web3ednevnikbackend.service.users;


import com.nikola.web3ednevnikbackend.dto.users.MonAdminRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.MonAdminResponseDTO;
import java.util.List;
import java.util.UUID;

public interface Mon_AdminService {

    List<MonAdminResponseDTO> listAllMon_Admins();
    MonAdminResponseDTO getAdminById(UUID id);
    MonAdminResponseDTO createMonAdminUser(MonAdminRequestDTO monAdminRequestDTO);

}
