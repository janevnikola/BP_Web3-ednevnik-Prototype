package com.nikola.web3ednevnikbackend.service.weeklyPlansAndActivities;

import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanRequestDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanResponseDTO;

import java.util.List;
import java.util.UUID;

public interface NedelenPlanService {
    List<NedelenPlanResponseDTO> getAllNedelniPlanovi();
    NedelenPlanResponseDTO getNedelenPlanById(UUID id);

    NedelenPlanResponseDTO createNedelenPlan(NedelenPlanRequestDTO nedelenPlanRequestDTO);
    List<AktivnostZaNedelenPlanResponseDTO> getAktivnostiZaNedelenPlan(UUID nedelenPlanId);
}
