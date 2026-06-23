package com.nikola.web3ednevnikbackend.dto.users;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class KorisnikSecurityDTO {

    private UUID id;
    private String e_posta;
    private String lozinka;
    private String ime;
    private String prezime;
    private Boolean active;
}
