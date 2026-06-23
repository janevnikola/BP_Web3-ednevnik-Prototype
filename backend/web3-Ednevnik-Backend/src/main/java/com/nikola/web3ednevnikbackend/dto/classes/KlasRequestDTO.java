package com.nikola.web3ednevnikbackend.dto.classes;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class KlasRequestDTO {
    @NotBlank(message = "Година на слушање е задолжителна")
    @Size(max = 10)
    private String godinaNaSlusanje;

    @NotNull(message = "Паралелката е задолжителна")
    private Character paralelka;

    @NotNull(message = "Одделението е задолжително")
    private Integer oddelenie;




    @NotNull(message = "Класниот раководител мора да биде избран")
    private UUID klasenRakovoditelId;
}
