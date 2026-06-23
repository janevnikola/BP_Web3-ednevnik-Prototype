package com.nikola.web3ednevnikbackend.dto.schedules;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class RasporedRequestDTO {
    @NotBlank(message = "Насловот не смее да биде празен")
    private String naslov;

    @NotBlank(message = "Типот на распоред е задолжителен")
    private String tipRaspored;

    @NotNull(message = "ID на директорот е задолжително")
    private UUID izgotvenOdId;
    @NotNull
    private UUID klasId;
}
