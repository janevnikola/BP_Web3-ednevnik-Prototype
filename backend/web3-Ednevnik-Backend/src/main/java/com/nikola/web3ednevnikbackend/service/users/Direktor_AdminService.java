package com.nikola.web3ednevnikbackend.service.users;

import com.nikola.web3ednevnikbackend.dto.users.*;
import java.util.List;
import java.util.UUID;

public interface Direktor_AdminService {

    List<DirektorAdminResponseDTO> listAllDirektor_Admins();
    DirektorAdminResponseDTO getDirektorAdminById(UUID id);
    DirektorAdminResponseDTO createDirektorAdminUser(DirektorAdminRequestDTO direktorAdminRequestDTO);
    void removeDirektorAdminRole(UUID id);
}
