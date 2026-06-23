package com.nikola.web3ednevnikbackend.dto.users.mappers;

import com.nikola.web3ednevnikbackend.dto.users.BlagajnikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.BlagajnikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.RoditelRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.RoditelResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.*;
import org.springframework.stereotype.Component;

@Component
public class RoditelMapper {
    public Roditel toEntity(RoditelRequestDTO dto, Admin_User adminUser) {

        // Прво се креира Korisnik,
        Korisnik korisnik = new Korisnik();
        korisnik.setE_posta(dto.getE_posta());
        korisnik.setLozinka(dto.getLozinka());
        korisnik.setIme(dto.getIme());
        korisnik.setPrezime(dto.getPrezime());
        korisnik.setPol(dto.getPol());
        korisnik.setAdresa(dto.getAdresa());
        korisnik.setKreiranOd_id(adminUser);  // FK
        korisnik.setActive(true);
        // Потоа Blagajnik кој го користи истиот ID (MapsId)
        Roditel roditel = new Roditel();
        roditel.setKorisnik(korisnik);

        roditel.setActive(true);

        return roditel;
    }

    public RoditelResponseDTO toDTO(Roditel entity) {

        Korisnik k = entity.getKorisnik();

        return new RoditelResponseDTO(
                k.getId(),
                k.getE_posta(),
                k.getIme(),
                k.getPrezime(),
                k.getPol(),
                k.getAdresa(),
                k.getKreiranOd_id().getId(),
                entity.getMetamusk_adresa(),
                entity.getActive()
        );
    }

}
