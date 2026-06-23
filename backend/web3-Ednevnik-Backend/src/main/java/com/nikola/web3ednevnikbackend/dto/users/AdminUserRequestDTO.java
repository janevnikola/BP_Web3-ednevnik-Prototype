package com.nikola.web3ednevnikbackend.dto.users;

import com.nikola.web3ednevnikbackend.model.users.Admin_User;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminUserRequestDTO {

    @NotBlank(message = "Е-поштата е задолжителна")
    @Email(message = "Внесете валидна е-пошта адреса")
    @Size(max = 100, message = "Е-поштата не може да биде подолга од 100 карактери")
    private String e_posta;

    @NotBlank(message = "Лозинката е задолжителна")
    @Size(min = 6, max = 255, message = "Лозинката мора да биде помеѓу 6 и 255 карактери")
    private String lozinka;

    @NotBlank(message = "Името е задолжително")
    @Size(min = 2, max = 30, message = "Името мора да биде помеѓу 2 и 30 карактери")
    @Pattern(regexp = "^[A-Za-zА-Ша-ш\\s]+$", message = "Името може да содржи само букви")
    private String ime;

    @NotBlank(message = "Презимето е задолжително")
    @Size(min = 2, max = 30, message = "Презимето мора да биде помеѓу 2 и 30 карактери")
    @Pattern(regexp = "^[A-Za-zА-Ша-ш\\s]+$", message = "Презимето може да содржи само букви")
    private String prezime;



    public Admin_User toEntity() {
        Admin_User admin = new Admin_User();
        admin.setE_posta(this.e_posta);
        admin.setLozinka(this.lozinka);
        admin.setIme(this.ime);
        admin.setPrezime(this.prezime);

        return admin;
    }
}
