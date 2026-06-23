package com.nikola.web3ednevnikbackend.dto.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UcenikRequestDTO {

        @NotBlank(message = "Е-пошта не смее да биде празна")
        @Email(message = "Невалидна е-пошта")
        @Size(max = 100)
        private String e_posta;

        @NotBlank(message = "Лозинка не смее да биде празна")
        @Size(min = 6, max = 255)
        private String lozinka;

        @NotBlank(message = "Име не смее да биде празно")
        @Size(max = 30)
        private String ime;

        @NotBlank(message = "Презиме не смее да биде празно")
        @Size(max = 30)
        private String prezime;

        @NotBlank(message = "Пол не смее да биде празен")
        @Size(max = 10)
        private String pol;

        @Size(max = 100)
        private String adresa;



        @NotBlank(message = "Местото на раѓање не смее да биде празно")
        @Size(max = 30)
        private String mestoNaRagjanje;

        @NotBlank(message = "Мобилен не смее да биде празен")
        @Size(max = 15)
        private String mobilenTelefon;

        @NotNull(message = "Датумот на раѓање е задолжителен")
        private LocalDate datumNaRagjanje;


        @NotNull(message = "Стрателот мора да биде избран")
        private UUID staratelId;




        @NotNull(message = "kreiranOd_id не смее да биде null")
        private UUID kreiranOdId;  // Direktor_Admin
    }