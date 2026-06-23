package com.nikola.web3ednevnikbackend.dto.schedules;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class CasResponseDTO {
    private UUID id;
    private String ime;
    private Integer reden_cas;
    private UUID predmet_Id;
    private Boolean active;
    private String denVo_Nedelata;
}
