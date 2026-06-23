package com.nikola.web3ednevnikbackend.dto.schedules;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class CasRequestDTO {
    @NotNull(message = "Imeto e zadolzitelno")
    private String ime;
    @NotNull(message = "Редниот час е задолжителен")
    private Integer reden_cas;

    @NotBlank(message = "Денот во неделата е задолжителен")
    private String denVo_Nedelata;

    @NotNull(message = "Преметот е задолжителен")
    private UUID predmet_Id;

}
