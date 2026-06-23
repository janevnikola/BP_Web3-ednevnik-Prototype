package com.nikola.web3ednevnikbackend.dto.weeklyplans;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class AddNedelniAktivnostiVoNedelenPlanRequestDTO {

    @NotNull(message = "Aktivnost id is required")
    private UUID aktivnostZaNedelenPlanId;
}
