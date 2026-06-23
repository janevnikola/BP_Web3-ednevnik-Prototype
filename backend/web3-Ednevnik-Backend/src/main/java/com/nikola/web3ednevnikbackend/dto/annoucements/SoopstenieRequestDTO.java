package com.nikola.web3ednevnikbackend.dto.annoucements;



import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class SoopstenieRequestDTO {

    @NotBlank(message = "Насловот е задолжителен")
    @Size(min = 3, max = 30, message = "Насловот мора да биде помеѓу 3 и 30 карактери")
    private String naslov;

    @NotBlank(message = "Содржината е задолжителна")
    @Size(min = 10, max = 2000, message = "Содржината мора да биде помеѓу 10 и 2000 карактери")
    private String sodrzina;

    @NotNull(message = "Датумот на креирање е задолжителен")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate kreiranoNa;

    @NotNull(message = "Класот е задолжителен")
    private UUID zaKlasId;

    @NotNull(message = "Класниот раководител е задолжителен")
    private UUID postiranoOdId; // Klasen_Rakovoditel ID


}