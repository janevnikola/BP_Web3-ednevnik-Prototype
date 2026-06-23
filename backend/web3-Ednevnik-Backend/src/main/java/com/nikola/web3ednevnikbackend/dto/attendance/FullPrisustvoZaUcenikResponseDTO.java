package com.nikola.web3ednevnikbackend.dto.attendance;

import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.ucenikRezultati.PredmetRezultatDTO;
import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class FullPrisustvoZaUcenikResponseDTO {
    //ucenik info:
    private UUID ucenikId;
    private String ime;
    private String prezime;
    private UUID classId;
    private List<PrisustvoDetalDTO> prisustva; //ovde se sodrzi i imeto na nastavnikot i site prisustva

}
