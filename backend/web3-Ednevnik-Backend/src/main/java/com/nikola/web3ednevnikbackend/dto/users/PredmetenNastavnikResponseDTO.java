package com.nikola.web3ednevnikbackend.dto.users;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class PredmetenNastavnikResponseDTO {
    private UUID id;
    private String e_posta;
    private String ime;
    private String prezime;
    private String pol;
    private String adresa;
    private UUID kreiranOd_Id;
    private Boolean active;
}
