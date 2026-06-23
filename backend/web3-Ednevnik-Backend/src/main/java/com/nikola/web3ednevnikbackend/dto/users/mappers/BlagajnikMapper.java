package com.nikola.web3ednevnikbackend.dto.users.mappers;



import com.nikola.web3ednevnikbackend.dto.users.BlagajnikRequestDTO;
import com.nikola.web3ednevnikbackend.dto.users.BlagajnikResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Admin_User;
import com.nikola.web3ednevnikbackend.model.users.Blagajnik;
import com.nikola.web3ednevnikbackend.model.users.Direktor_Admin;
import com.nikola.web3ednevnikbackend.model.users.Korisnik;
import org.springframework.stereotype.Component;

@Component
public class BlagajnikMapper {


    public Blagajnik toEntity(BlagajnikRequestDTO dto, Admin_User adminUser) {

        // Прво се креира Korisnik, бидејќи Blagajnik го мапира истото ID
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
        Blagajnik blagajnik = new Blagajnik();
        blagajnik.setKorisnik(korisnik);
        blagajnik.setActive(true);

        return blagajnik;
    }


    public BlagajnikResponseDTO toDTO(Blagajnik entity) {

        Korisnik k = entity.getKorisnik();

        return new BlagajnikResponseDTO(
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
