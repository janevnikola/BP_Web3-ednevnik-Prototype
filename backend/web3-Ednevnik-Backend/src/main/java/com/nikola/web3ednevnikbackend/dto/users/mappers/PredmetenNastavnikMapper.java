package com.nikola.web3ednevnikbackend.dto.users.mappers;

import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.PredmetenNastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Klasen_Rakovoditel;
import com.nikola.web3ednevnikbackend.model.users.Korisnik;
import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import com.nikola.web3ednevnikbackend.model.users.Predmeten_Nastavnik;
import org.springframework.stereotype.Component;

@Component
public class PredmetenNastavnikMapper {

    public Predmeten_Nastavnik toEntity(Nastavnik nastavnik) {
        Predmeten_Nastavnik entity = new Predmeten_Nastavnik();
        entity.setNastavnik(nastavnik);
        entity.setActive(true);
        return entity;
    }

    public PredmetenNastavnikResponseDTO toDTO(Predmeten_Nastavnik entity) {

        Nastavnik n = entity.getNastavnik();
        Korisnik k = n.getKorisnik();

        return new PredmetenNastavnikResponseDTO(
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
