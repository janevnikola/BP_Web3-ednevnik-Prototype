package com.nikola.web3ednevnikbackend.dto.subjects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class PredmetRequestDTO {

    @NotBlank(message = "Името на предметот е задолжително")
    @NotNull
    @Size(min = 2, max = 30, message = "Името мора да биде помеѓу 2 и 30 карактери")
    private String ime;
    @NotNull(message = "Предметот мора да има фонд на часови")
    private Integer fond_casovi;

}
