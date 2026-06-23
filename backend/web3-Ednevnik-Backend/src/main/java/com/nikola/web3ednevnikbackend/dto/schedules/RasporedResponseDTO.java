package com.nikola.web3ednevnikbackend.dto.schedules;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class RasporedResponseDTO {
    private UUID id;
    private String naslov;
    private String tipRaspored;
    private UUID izgotvenOdId;
    private Boolean active;

}
