package com.nikola.web3ednevnikbackend.dto.weeklyplans;

import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class AktivnostZaNedelenPlanRequestDTO {
    @NotBlank(message = "Насловот е задолжителен")
    @Size(max = 30, message = "Насловот не смее да биде подолг од 30 карактери")
    private String naslov;

    @NotBlank(message = "Описот е задолжителен")
    @Size(max = 80, message = "Описот не смее да биде подолг од 80 карактери")
    private String opis;

    @NotBlank(message = "Денот во неделата е задолжителен")
    @Size(max = 10, message = "Денот не смее да биде подолг од 10 карактери")
    private String denVoNedelata;

    @NotNull(message = "предметот е задолжителен")
    private UUID predmet_id;
    }
