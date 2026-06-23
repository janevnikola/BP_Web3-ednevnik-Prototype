package com.nikola.web3ednevnikbackend.dto.subjects;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class PredmetResponseDTO {
    private UUID id;
    private String ime;

    private Integer fond_casovi;


    private Boolean active;
}
