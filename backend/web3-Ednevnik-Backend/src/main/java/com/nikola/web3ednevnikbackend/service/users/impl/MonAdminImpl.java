package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.users.AdminUserRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.AdminUserResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.MonAdminRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.MonAdminResponseDTO;
import com.nikola.web3ednevnikbackend.repository.usersRepository.Mon_AdminRepository;
import com.nikola.web3ednevnikbackend.service.users.AdminUserService;
import com.nikola.web3ednevnikbackend.service.users.Mon_AdminService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MonAdminImpl implements Mon_AdminService {
    private final Mon_AdminRepository mon_AdminRepository;
    private final AdminUserService adminUserService;
    private final PasswordEncoder passwordEncoder;

    public MonAdminImpl(Mon_AdminRepository monAdminRepository, AdminUserService adminUserService, PasswordEncoder passwordEncoder) {
        mon_AdminRepository = monAdminRepository;
        this.adminUserService = adminUserService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<MonAdminResponseDTO> listAllMon_Admins() {
        return this.mon_AdminRepository.findAllMon_Admins();
    }

    @Override
    public MonAdminResponseDTO getAdminById(UUID id) {
        return this.mon_AdminRepository.findMonAdminBy_Id(id);
    }

    @Override
    public MonAdminResponseDTO createMonAdminUser(MonAdminRequestDTO monAdminRequestDTO) {

        String encodedPass = passwordEncoder.encode( monAdminRequestDTO.getLozinka());

        AdminUserRequestDTO adminUserRequestDto = new AdminUserRequestDTO(
                monAdminRequestDTO.getE_posta(),
                encodedPass,
                monAdminRequestDTO.getIme(),
                monAdminRequestDTO.getPrezime()
                );

        AdminUserResponseDTO baseAdmin = adminUserService.createAdminUser(adminUserRequestDto);


    UUID AdminUserId = baseAdmin.getId();
    this.mon_AdminRepository.createMon_Admin(AdminUserId, true);

    MonAdminResponseDTO monAdminResponseDTO = this.mon_AdminRepository.findMonAdminBy_Id(AdminUserId);
        return monAdminResponseDTO;
    }
}
