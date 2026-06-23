package com.nikola.web3ednevnikbackend.dto.users.mappers;

import com.nikola.web3ednevnikbackend.dto.users.DirektorAdminRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.DirektorAdminResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.MonAdminRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.MonAdminResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Admin_User;
import com.nikola.web3ednevnikbackend.model.users.Direktor_Admin;
import com.nikola.web3ednevnikbackend.model.users.Mon_Admin;
import com.nikola.web3ednevnikbackend.repository.usersRepository.Mon_AdminRepository;
import org.springframework.stereotype.Component;

@Component
public class MonAdminMapper {
    // RequestDTO → Entity
    public Mon_Admin toEntity(MonAdminRequestDTO dto) {


        Admin_User admin = new Admin_User();//Foreign key
        admin.setE_posta(dto.getE_posta());
        admin.setLozinka(dto.getLozinka());
        admin.setIme(dto.getIme());
        admin.setPrezime(dto.getPrezime());
        admin.setActive(true);
        Mon_Admin mon = new Mon_Admin();
        mon.setAdminUser(admin);
        return mon;
    }

    // Entity → ResponseDTO
    public MonAdminResponseDTO toDTO(Mon_Admin entity) {

        return new MonAdminResponseDTO(
                entity.getId(),
                entity.getAdminUser().getE_posta(),
                entity.getAdminUser().getIme(),
                entity.getAdminUser().getPrezime(),
                entity.getActive()
        );
    }
}
