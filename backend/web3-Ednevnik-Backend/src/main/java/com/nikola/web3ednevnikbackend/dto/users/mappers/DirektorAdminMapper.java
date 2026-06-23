package com.nikola.web3ednevnikbackend.dto.users.mappers;

import com.nikola.web3ednevnikbackend.dto.users.DirektorAdminRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.DirektorAdminResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Admin_User;
import com.nikola.web3ednevnikbackend.model.users.Direktor_Admin;
import com.nikola.web3ednevnikbackend.model.users.Mon_Admin;
import org.springframework.stereotype.Component;

@Component
public class DirektorAdminMapper {

    public Direktor_Admin toEntity(DirektorAdminRequestDTO dto, Mon_Admin monAdmin) {

        Admin_User admin = new Admin_User();
        admin.setE_posta(dto.getE_posta());
        admin.setLozinka(dto.getLozinka());
        admin.setIme(dto.getIme());
        admin.setPrezime(dto.getPrezime());
        admin.setActive(true); //default
        Direktor_Admin direktor = new Direktor_Admin();
        direktor.setAdminUser(admin);
        direktor.setKreiranOd(monAdmin);

        return direktor;
    }

    public DirektorAdminResponseDTO toDTO(Direktor_Admin entity) {

        return new DirektorAdminResponseDTO(
                entity.getId(),
                entity.getAdminUser().getE_posta(),
                entity.getAdminUser().getIme(),
                entity.getAdminUser().getPrezime(),
                entity.getKreiranOd().getId(),
                entity.getActive()
        );
    }
}
