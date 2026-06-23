package com.nikola.web3ednevnikbackend.dto.weeklyplans;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Data
@AllArgsConstructor
public class NedelenPlanSoAktivnostiResponseDTO {

    private UUID id;
    private UUID classId;
    private LocalDate datumOd;
    private LocalDate datumDo;
    private Boolean active;

    private Map<String, List<AktivnostZaNedelenPlanResponseDTO>> timetable;
}
