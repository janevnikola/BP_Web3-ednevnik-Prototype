package com.nikola.web3ednevnikbackend.dto.weeklyplans;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class NedelenPlanResponseDTO {
    private UUID id;
    private LocalDate datumOd;
    private LocalDate datumDo;
    private UUID sledenOdKlasId;
    private Boolean active;
}
