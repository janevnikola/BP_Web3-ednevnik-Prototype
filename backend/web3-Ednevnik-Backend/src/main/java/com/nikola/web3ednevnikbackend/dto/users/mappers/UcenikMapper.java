package com.nikola.web3ednevnikbackend.dto.users.mappers;

import com.nikola.web3ednevnikbackend.dto.users.UcenikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.UcenikResponseDTO;
import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.Klas;
import com.nikola.web3ednevnikbackend.model.users.*;
import org.springframework.stereotype.Component;

@Component
public class UcenikMapper {

    // RequestDTO → Entity
    public Ucenik toEntity(
            UcenikRequestDTO dto,
            Admin_User adminUser,    // kreiranOd
            Roditel staratel,
            Klas klas) {

        // 1. Прво се креира Korisnik
        Korisnik korisnik = new Korisnik();
        korisnik.setE_posta(dto.getE_posta());
        korisnik.setLozinka(dto.getLozinka());
        korisnik.setIme(dto.getIme());
        korisnik.setPrezime(dto.getPrezime());
        korisnik.setPol(dto.getPol());
        korisnik.setAdresa(dto.getAdresa());
        korisnik.setKreiranOd_id(adminUser);
        korisnik.setActive(true);

        // 2. Потоа Ucenik
        Ucenik ucenik = new Ucenik();
        ucenik.setKorisnik(korisnik);
        ucenik.setMestoNaRagjanje(dto.getMestoNaRagjanje());
        ucenik.setMobilenTelefon(dto.getMobilenTelefon());
        ucenik.setDatumNaRagjanje(dto.getDatumNaRagjanje());
        ucenik.setStaratel(staratel);
        ucenik.setUciVoKlas(klas);
        ucenik.setActive(true);

        return ucenik;
    }


    public UcenikResponseDTO toDTO(Ucenik entity) {

        Korisnik k = entity.getKorisnik();

        return new UcenikResponseDTO(
                k.getId(),
                k.getE_posta(),
                k.getIme(),
                k.getPrezime(),
                k.getPol(),
                k.getAdresa(),

                entity.getMestoNaRagjanje(),
                entity.getMobilenTelefon(),
                entity.getDatumNaRagjanje(),

                entity.getStaratel().getId(),
                entity.getUciVoKlas().getId(),
                k.getKreiranOd_id().getId(),
                entity.getActive()
        );
    }
}
