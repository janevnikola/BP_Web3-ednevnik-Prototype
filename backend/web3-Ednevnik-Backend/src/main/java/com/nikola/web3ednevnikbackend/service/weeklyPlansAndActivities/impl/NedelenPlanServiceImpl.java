package com.nikola.web3ednevnikbackend.service.weeklyPlansAndActivities.impl;

import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanRequestDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository.AktivnostZa_NedelenPlanRepository;
import com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository.NedelenPlanOpfakjaAktivnostiRepository;
import com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository.NedelenPlanRepository;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.KlasService;
import com.nikola.web3ednevnikbackend.service.weeklyPlansAndActivities.NedelenPlanService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class NedelenPlanServiceImpl implements NedelenPlanService {
    private final NedelenPlanRepository nedelenPlanRepository;
    private final KlasService klasService;
    private final AktivnostZa_NedelenPlanRepository aktivnostza_NedelenPlanRepository;
    private final NedelenPlanOpfakjaAktivnostiRepository nedelenPlanOpfakjaAktivnostiRepository;

    public NedelenPlanServiceImpl(NedelenPlanRepository nedelenPlanRepository, KlasService klasService, AktivnostZa_NedelenPlanRepository aktivnostzaNedelenPlanRepository, NedelenPlanOpfakjaAktivnostiRepository nedelenPlanOpfakjaAktivnostiRepository) {
        this.nedelenPlanRepository = nedelenPlanRepository;
        this.klasService = klasService;
        aktivnostza_NedelenPlanRepository = aktivnostzaNedelenPlanRepository;
        this.nedelenPlanOpfakjaAktivnostiRepository = nedelenPlanOpfakjaAktivnostiRepository;
    }

    @Override
    public List<NedelenPlanResponseDTO> getAllNedelniPlanovi() {
        return this.nedelenPlanRepository.findAllNedelniPlanovi();
    }

    @Override
    public NedelenPlanResponseDTO getNedelenPlanById(UUID id) {
        if(id == null) {
            throw new IllegalArgumentException("id must not be null");
        }
        return this.nedelenPlanRepository.findNedelnenPlanById(id);
    }

    @Override
    public NedelenPlanResponseDTO createNedelenPlan(NedelenPlanRequestDTO nedelenPlanRequestDTO) {


        klasService.getKlasById(nedelenPlanRequestDTO.getSledenOdKlasId());

        NedelenPlanResponseDTO existingPlan =
                nedelenPlanRepository.findNedelenPlanBySledenOdKlas(nedelenPlanRequestDTO.getSledenOdKlasId());
        if (existingPlan != null) {
            throw new IllegalArgumentException("Веќе постои неделен план за овој клас.");
        }
        nedelenPlanRepository.createNedelenPlan(
                nedelenPlanRequestDTO.getDatumOd(),
                nedelenPlanRequestDTO.getDatumDo(),
                nedelenPlanRequestDTO.getSledenOdKlasId(),
                true
        );

        NedelenPlanResponseDTO newPlan =
                nedelenPlanRepository.findNedelenPlanBySledenOdKlas(nedelenPlanRequestDTO.getSledenOdKlasId());

        if (newPlan == null) {
            throw new RuntimeException("Failed to retrieve Nedelen Plan after creation.");
        }
          return newPlan;
    }

    @Override
    public List<AktivnostZaNedelenPlanResponseDTO> getAktivnostiZaNedelenPlan(UUID planId) {

        if(planId == null) {
            throw new IllegalArgumentException("planId must not be null");
        }
        this.nedelenPlanRepository.findNedelnenPlanById(planId);
        return nedelenPlanOpfakjaAktivnostiRepository.findActivitiesByNedelenPlanId(planId);
    }
}
