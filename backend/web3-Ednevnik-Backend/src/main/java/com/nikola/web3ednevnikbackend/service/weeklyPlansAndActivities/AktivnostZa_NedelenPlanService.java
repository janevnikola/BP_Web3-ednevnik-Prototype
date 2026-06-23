package com.nikola.web3ednevnikbackend.service.weeklyPlansAndActivities;

import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanRequestDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanResponseDTO;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

public interface AktivnostZa_NedelenPlanService {
    List<AktivnostZaNedelenPlanResponseDTO> getAllAktivnostiZa_NedelenPlan();
    AktivnostZaNedelenPlanResponseDTO getAktivnostZaNedelenPlanById(UUID id);

    AktivnostZaNedelenPlanResponseDTO createAktivnostZa_NedelenPlan(AktivnostZaNedelenPlanRequestDTO aktivnostZaNedelenPlanRequestDTO);

    void addAktivnostZaNedelenPlanToNedelenPlan(UUID nedelenPlanId, @NotNull(message = "KlasenRakovoditel id is required") UUID aktivnostZaNedelenPlanId);
}
