package com.nikola.web3ednevnikbackend.dto.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class RoditelRequestDTO {
    // Admin_User
    @NotBlank(message = "Е-пошта не смее да биде празна")
    @Email(message = "Невалидна е-пошта")
    @Size(max = 100, message = "Е-пошта не смее да биде подолга од 100 карактери")
    private String e_posta;

    @NotBlank(message = "Лозинка не смее да биде празна")
    @Size(min = 6, max = 255, message = "Лозинката мора да биде помеѓу 6 и 255 карактери")
    private String lozinka;

    @NotBlank(message = "Име не смее да биде празно")
    @Size(max = 30, message = "Име не смее да биде подолго од 30 карактери")
    private String ime;

    @NotBlank(message = "Презиме не смее да биде празно")
    @Size(max = 30, message = "Презиме не смее да биде подолго од 30 карактери")
    private String prezime;
    @NotBlank(message = "Пол не смее да биде празен")
    @Size(max = 10)
    private String pol;
    @Size(max = 100)
    private String adresa;

    @NotNull(message = "kreiranOd_id не смее да биде null")
    private UUID kreiranOdId;



}
