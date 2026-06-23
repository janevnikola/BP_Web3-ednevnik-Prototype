package com.nikola.web3ednevnikbackend.dto.attendance;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

import java.util.UUID;

@Data
@AllArgsConstructor
public class PrisustvaZaKlasResponseDTO {


    private UUID classId;
    private String godina;
    private Character paralelka;
    private Integer oddelenie;

    private List<UcenikPrisustvaDTO> ucenici;
}
