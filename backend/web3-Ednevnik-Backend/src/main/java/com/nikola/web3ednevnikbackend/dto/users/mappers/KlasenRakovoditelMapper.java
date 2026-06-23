package com.nikola.web3ednevnikbackend.dto.users.mappers;

import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Klasen_Rakovoditel;
import com.nikola.web3ednevnikbackend.model.users.Korisnik;
import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import org.springframework.stereotype.Component;

@Component
public class KlasenRakovoditelMapper {


    public Klasen_Rakovoditel toEntity(Nastavnik nastavnik) {
        Klasen_Rakovoditel entity = new Klasen_Rakovoditel();
        entity.setNastavnik(nastavnik);
        entity.setActive(true); //default
        return entity;
    }


    public KlasenRakovoditelResponseDTO toDTO(Klasen_Rakovoditel entity) {

        Nastavnik n = entity.getNastavnik();
        Korisnik k = n.getKorisnik();

        return new KlasenRakovoditelResponseDTO(
                entity.getId(),
                k.getE_posta(),
                k.getIme(),
                k.getPrezime(),
                k.getPol(),
                k.getAdresa(),
                k.getKreiranOd_id().getId(),
                entity.getActive()
        );
    }
}
