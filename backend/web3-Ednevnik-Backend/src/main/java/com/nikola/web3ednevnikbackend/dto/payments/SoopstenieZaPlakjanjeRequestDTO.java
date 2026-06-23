package com.nikola.web3ednevnikbackend.dto.payments;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class SoopstenieZaPlakjanjeRequestDTO {
    @NotBlank(message = "Насловот е задолжителен")
    @Size(max = 100, message = "Насловот не смее да биде подолг од 100 карактери")
    private String naslov;

    @NotBlank(message = "Содржината е задолжителна")
    private String sodrzina;

    @NotNull(message = "Износот е задолжителен")
    @DecimalMin(value = "0.0", inclusive = false, message = "Износот мора да биде поголем од 0")
    @Digits(integer = 20, fraction = 18, message = "Невалиден формат за износ")
    private BigDecimal iznos;

    @NotBlank(message = "Валутата е задолжителна")
    @Size(max = 10, message = "Валутата не смее да биде подолга од 10 карактери")
    private String valuta;

    @NotNull(message = "Рокот за плаќање е задолжителен")
    private LocalDate rokZaPlakjanje;


    private UUID sozdadenoOdBlagajnikId;
}
