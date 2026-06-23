package com.nikola.web3ednevnikbackend.dto.attendance;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class  PrisustvoResponseDTO {

    private UUID id;
    private LocalDate datum;
    private String status;
    private String zabeleska;
    private UUID evidentiranoOd;
    private UUID seOdnesuvaNaUcenikot;
    private UUID zaCasot;
}
