package com.nikola.web3ednevnikbackend.dto.attendance;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UcenikPrisustvaDTO {
    private UUID ucenikId;
    private String ime;
    private String prezime;

    private List<PrisustvoDetalDTO> prisustva;
}
