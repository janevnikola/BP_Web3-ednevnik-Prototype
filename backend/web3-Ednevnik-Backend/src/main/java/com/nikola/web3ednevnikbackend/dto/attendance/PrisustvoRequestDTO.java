package com.nikola.web3ednevnikbackend.dto.attendance;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class PrisustvoRequestDTO {
    @NotNull(message = "Датумот е задолжителен")
    private LocalDate datum;

    @NotBlank(message = "Статусот е задолжителен")
    private String status;

    private String zabeleska;

    @NotNull(message = "Наставникот што евидентира е задолжителен")
    private UUID evidentiranoOdId;

    @NotNull(message = "Ученикот е задолжителен")
    private UUID seOdnesuvaNaUcenikotId;

    @NotNull(message = "Часот е задолжителен")
    private UUID zaCasotId;
}
