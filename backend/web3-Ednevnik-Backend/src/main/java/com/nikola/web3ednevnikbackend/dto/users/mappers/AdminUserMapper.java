package com.nikola.web3ednevnikbackend.dto.users.mappers;

import com.nikola.web3ednevnikbackend.dto.users.AdminUserRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.AdminUserResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Admin_User;
import com.nikola.web3ednevnikbackend.model.users.Admin_User;
import org.springframework.stereotype.Component;

@Component
public class AdminUserMapper {

    public Admin_User toEntity(AdminUserRequestDTO dto) {
        Admin_User adminUser = new Admin_User();
        adminUser.setE_posta(dto.getE_posta());
        adminUser.setLozinka(dto.getLozinka()); // encode во Service
        adminUser.setIme(dto.getIme());
        adminUser.setPrezime(dto.getPrezime());
        adminUser.setActive(true); // default
        return adminUser;
    }

    public AdminUserResponseDTO toDTO(Admin_User entity) {
        return new AdminUserResponseDTO(
                entity.getId(),
                entity.getE_posta(),
                entity.getIme(),
                entity.getPrezime(),
                entity.getActive()
        );
    }
}
