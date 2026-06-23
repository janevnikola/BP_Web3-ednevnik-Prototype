package com.nikola.web3ednevnikbackend.dto.weeklyplans;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class NedelenPlanRequestDTO {
    @NotNull(message = "Датум од е задолжителен")
    private LocalDate datumOd;

    @NotNull(message = "Датум до е задолжителен")
    private LocalDate datumDo;

    @NotNull(message = "Класот мора да биде избран")
    private UUID sledenOdKlasId;


}
