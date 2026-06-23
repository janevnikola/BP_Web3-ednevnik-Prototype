package com.nikola.web3ednevnikbackend.service.users;


import com.nikola.web3ednevnikbackend.dto.users.AdminSecurityDTO;
import com.nikola.web3ednevnikbackend.dto.users.AdminUserRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.AdminUserResponseDTO;

import java.util.List;
import java.util.UUID;

public interface AdminUserService {


    List<AdminUserResponseDTO> listAllAdmins();
    AdminUserResponseDTO getAdminUserById(UUID id);

    AdminUserResponseDTO createAdminUser(AdminUserRequestDTO adminUserRequestDTO);
    AdminUserResponseDTO getAdminUserByEmail(String e_posta);
    AdminSecurityDTO getAdminUserSecurityDTOByEmail(String e_posta);
    void deleteAdminUserById(UUID id);
}
