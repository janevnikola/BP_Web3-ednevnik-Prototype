package com.nikola.web3ednevnikbackend.dto.schedules;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Data
@AllArgsConstructor
public class RasporedSoCasoviResponseDTO {
    private UUID id;
    private String naslov;
    private String tip;


    private Map<String, List<CasResponseDTO>> timetable;
}
