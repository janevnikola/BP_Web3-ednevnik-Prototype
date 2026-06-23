package com.nikola.web3ednevnikbackend.dto.users;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UcenikResponseDTO {
    private UUID id;
    private String e_posta;
    private String ime;
    private String prezime;
    private String pol;
    private String adresa;

    private String mestoNaRagjanje;
    private String mobilenTelefon;
    private LocalDate datumNaRagjanje;

    private UUID staratelId;
    private UUID uciVoKlasId;
    private UUID kreiranOdId;
    private Boolean active;
}

