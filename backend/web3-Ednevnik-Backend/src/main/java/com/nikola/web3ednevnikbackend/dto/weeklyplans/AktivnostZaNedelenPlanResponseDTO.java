package com.nikola.web3ednevnikbackend.dto.weeklyplans;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class AktivnostZaNedelenPlanResponseDTO {
    private UUID id;
    private String naslov;
    private String opis;
    private Boolean active;
    private String denVo_Nedelata;
    private UUID predmetId;
}
