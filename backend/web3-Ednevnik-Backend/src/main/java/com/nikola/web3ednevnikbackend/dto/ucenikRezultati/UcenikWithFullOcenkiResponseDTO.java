package com.nikola.web3ednevnikbackend.dto.ucenikRezultati;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UcenikWithFullOcenkiResponseDTO {
    //ucenik info:
    private UUID ucenikId;
    private String ime;
    private String prezime;

    private List<PredmetRezultatDTO> predmeti;

}
