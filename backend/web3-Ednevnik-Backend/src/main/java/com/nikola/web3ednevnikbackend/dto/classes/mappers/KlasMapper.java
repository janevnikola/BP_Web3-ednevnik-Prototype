package com.nikola.web3ednevnikbackend.dto.classes.mappers;

import com.nikola.web3ednevnikbackend.dto.classes.KlasRequestDTO;
import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.Klas;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.Raspored;
import com.nikola.web3ednevnikbackend.model.users.Klasen_Rakovoditel;
import org.springframework.stereotype.Component;

@Component
public class KlasMapper {


    public Klas toEntity(
            KlasRequestDTO dto,
            Raspored raspored,
            Klasen_Rakovoditel rakovoditel
    ) {
        Klas klas = new Klas();

        klas.setGodinaNa_Slusanje(dto.getGodinaNaSlusanje());
        klas.setParalelka(dto.getParalelka());
        klas.setOddelenie(dto.getOddelenie());
        klas.setKoristiRaspored(raspored);
        klas.setKlasenRakovoditel(rakovoditel);
        klas.setActive(true);

        return klas;
    }


    public KlasResponseDTO toDTO(Klas klas) {
        return new KlasResponseDTO(
                klas.getId(),
                klas.getGodinaNa_Slusanje(),
                klas.getParalelka(),
                klas.getOddelenie(),
                klas.getKoristiRaspored() != null
                        ? klas.getKoristiRaspored().getId()
                        : null,
                klas.getActive(),
                klas.getKlasenRakovoditel() != null
                        ? klas.getKlasenRakovoditel().getId()
                        : null
        );
    }
}
