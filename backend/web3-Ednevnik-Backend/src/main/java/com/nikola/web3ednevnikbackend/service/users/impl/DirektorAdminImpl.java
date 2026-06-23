package com.nikola.web3ednevnikbackend.service.users.impl;

import com.nikola.web3ednevnikbackend.dto.users.*;
import com.nikola.web3ednevnikbackend.repository.usersRepository.Direktor_AdminRepository;
import com.nikola.web3ednevnikbackend.service.users.AdminUserService;
import com.nikola.web3ednevnikbackend.service.users.Direktor_AdminService;
import com.nikola.web3ednevnikbackend.service.users.Mon_AdminService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DirektorAdminImpl implements Direktor_AdminService {
private final Direktor_AdminRepository direktorAdminRepository;
private final AdminUserService adminUserService;
private final Mon_AdminService monAdminService;
private final PasswordEncoder passwordEncoder;

    public DirektorAdminImpl(Direktor_AdminRepository direktorAdminRepository, AdminUserService adminUserService, Mon_AdminService monAdminService, PasswordEncoder passwordEncoder) {
        this.direktorAdminRepository = direktorAdminRepository;
        this.adminUserService = adminUserService;
        this.monAdminService = monAdminService;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public List<DirektorAdminResponseDTO> listAllDirektor_Admins() {
        return this.direktorAdminRepository.findAllDirektor_Admins();
    }

    @Override
    public DirektorAdminResponseDTO getDirektorAdminById(UUID id) {
        return this.direktorAdminRepository.findDirektor_AdminById(id);
    }

    @Override
    public DirektorAdminResponseDTO createDirektorAdminUser(DirektorAdminRequestDTO direktorAdminRequestDTO) {

        if (direktorAdminRequestDTO.getE_posta() == null || direktorAdminRequestDTO.getE_posta().isEmpty() ||
                direktorAdminRequestDTO.getLozinka() == null || direktorAdminRequestDTO.getLozinka().isEmpty() ||
                direktorAdminRequestDTO.getIme() == null || direktorAdminRequestDTO.getIme().isEmpty() ||
                direktorAdminRequestDTO.getPrezime() == null || direktorAdminRequestDTO.getPrezime().isEmpty() ||
                direktorAdminRequestDTO.getKreiranOdId() == null
        ) {

            throw new IllegalArgumentException("Invalid Direktor_Admin data");
        }
        String encodedPass = passwordEncoder.encode( direktorAdminRequestDTO.getLozinka());

        AdminUserRequestDTO adminUserRequestDto = new AdminUserRequestDTO(
                direktorAdminRequestDTO.getE_posta(),
                encodedPass,
                direktorAdminRequestDTO.getIme(),
                direktorAdminRequestDTO.getPrezime()
        );

        AdminUserResponseDTO baseAdmin = adminUserService.createAdminUser(adminUserRequestDto);

        //Direktor Admin: FK kon admin_user, FK kon Mon_Admin koj go kreiral
        UUID direktorAdminId = baseAdmin.getId();

        MonAdminResponseDTO kreiranOd = monAdminService.getAdminById(direktorAdminRequestDTO.getKreiranOdId());

        this.direktorAdminRepository.createDirektor_Admin(direktorAdminId, kreiranOd.getId(), true);

       DirektorAdminResponseDTO direktorAdminResponseDTO = this.getDirektorAdminById(direktorAdminId);
        return direktorAdminResponseDTO;
    }

    @Override
    public void removeDirektorAdminRole(UUID id) {
        if(id == null) {
            throw new IllegalArgumentException("Invalid Direktor_Admin id");
        }
        this.direktorAdminRepository.findDirektor_AdminById(id);
        this.direktorAdminRepository.deactivateDirektorAdminRole(id);
        this.adminUserService.deleteAdminUserById(id);
    }
}
