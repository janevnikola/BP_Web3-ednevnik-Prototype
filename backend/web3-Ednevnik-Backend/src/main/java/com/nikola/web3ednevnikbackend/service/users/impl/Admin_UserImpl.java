package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.users.AdminSecurityDTO;
import com.nikola.web3ednevnikbackend.dto.users.AdminUserRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.AdminUserResponseDTO;
import com.nikola.web3ednevnikbackend.model.exceptions.AdminUserAlreadyExistsException;
import com.nikola.web3ednevnikbackend.model.exceptions.AdminUserNotFoundException;
import com.nikola.web3ednevnikbackend.repository.usersRepository.AdminUserRepository;
import com.nikola.web3ednevnikbackend.service.users.AdminUserService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class Admin_UserImpl implements AdminUserService {
    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    public Admin_UserImpl(AdminUserRepository adminUserRepository, PasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<AdminUserResponseDTO> listAllAdmins() {
        return this.adminUserRepository.findAllAdminUsers();
    }

    @Override
    public AdminUserResponseDTO getAdminUserById(UUID id) {
        if(id==null){
            throw new IllegalArgumentException("Admin id cannot be null");
        }
        return adminUserRepository.findAdminUserBy_Id(id).orElseThrow(()->new AdminUserNotFoundException(id));
       }

    @Override
    public AdminUserResponseDTO createAdminUser(AdminUserRequestDTO dto) {

        if (dto.getE_posta() == null || dto.getE_posta().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if (adminUserRepository.findAdminUserIdByEmail(dto.getE_posta()) != null) {
            throw new AdminUserAlreadyExistsException();
        }

        String encodedPass = passwordEncoder.encode(dto.getLozinka());

       adminUserRepository.createAdmin_User(
                dto.getE_posta(),
                encodedPass,
                dto.getIme(),
                dto.getPrezime(),
                true
        );

        AdminUserResponseDTO adminUserResponseDTO = this.getAdminUserByEmail(dto.getE_posta());
        return adminUserResponseDTO;
    }

    @Override
    public AdminUserResponseDTO getAdminUserByEmail(String e_posta){
        if (e_posta==null || e_posta.isEmpty()){
            throw new IllegalArgumentException("eposta doesnt exist");
        }
        return this.adminUserRepository.findAdminUserIdByEmail(e_posta);
    }

    @Override
    public AdminSecurityDTO getAdminUserSecurityDTOByEmail(String e_posta) {
        if (e_posta==null || e_posta.isEmpty()){
            throw new IllegalArgumentException("eposta doesnt exist");
        }
     return this.adminUserRepository.findAdminSecurityDTOByEmail(e_posta).orElse(null);
    }


    @Override
    public void deleteAdminUserById(UUID id) {
        if(id == null){
            throw new IllegalArgumentException("id doesnt exist");
        }
        this.getAdminUserById(id);
        this.adminUserRepository.deactivateAdminUser(id);
    }

}

