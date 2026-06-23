package com.nikola.web3ednevnikbackend.dto.attendance;


import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class PrisustvoDetalDTO {
    private UUID id;
    private LocalDate datum;
    private String status;
    private String zabeleska;
    private NastavnikResponseDTO nastavnik;
    private CasResponseDTO cas;
}
