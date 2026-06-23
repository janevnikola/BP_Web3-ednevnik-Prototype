package com.nikola.web3ednevnikbackend.dto.users.mappers;



import com.nikola.web3ednevnikbackend.dto.users.NastavnikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Admin_User;
import com.nikola.web3ednevnikbackend.model.users.Direktor_Admin;
import com.nikola.web3ednevnikbackend.model.users.Korisnik;
import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import org.springframework.stereotype.Component;

@Component
public class NastavnikMapper {


    public Nastavnik toEntity(NastavnikRequestDTO dto, Admin_User adminUser) {

        // Прво креираме Korisnik, бидејќи Nastavnik го користи истиот ID
        Korisnik korisnik = new Korisnik();
        korisnik.setE_posta(dto.getE_posta());
        korisnik.setLozinka(dto.getLozinka());
        korisnik.setIme(dto.getIme());
        korisnik.setPrezime(dto.getPrezime());
        korisnik.setPol(dto.getPol());
        korisnik.setAdresa(dto.getAdresa());
        korisnik.setKreiranOd_id(adminUser);
        korisnik.setActive(true);


        Nastavnik nastavnik = new Nastavnik();
        nastavnik.setKorisnik(korisnik);
        nastavnik.setActive(true);

        return nastavnik;
    }


    public NastavnikResponseDTO toDTO(Nastavnik entity) {

        Korisnik k = entity.getKorisnik();

        return new NastavnikResponseDTO(
                k.getId(),
                k.getE_posta(),
                k.getIme(),
                k.getPrezime(),
                k.getPol(),
                k.getAdresa(),
                k.getKreiranOd_id().getId(),
                k.getActive()
        );
    }
}
