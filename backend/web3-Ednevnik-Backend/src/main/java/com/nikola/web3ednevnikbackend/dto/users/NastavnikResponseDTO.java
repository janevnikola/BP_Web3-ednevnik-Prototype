    package com.nikola.web3ednevnikbackend.dto.users;

    import lombok.AllArgsConstructor;
    import lombok.Data;

    import java.util.UUID;

    @Data
    @AllArgsConstructor
    public class NastavnikResponseDTO {
        private UUID id;               // Od Korisnik
        private String e_posta;        // Od Korisnik
        private String ime;            // Od Korisnik
        private String prezime;        // Od Korisnik
        private String pol;            // Od Korisnik
        private String adresa;         // Od Korisnik
        private UUID kreiranOdId;      // FK kon Direktor_Admin
        private Boolean active;
    }
