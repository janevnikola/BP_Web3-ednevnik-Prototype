package com.nikola.web3ednevnikbackend.service.weeklyPlansAndActivities.impl;

import com.nikola.web3ednevnikbackend.config.security.CustomUserDetails;
import com.nikola.web3ednevnikbackend.dto.subjects.PredmetResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanRequestDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities.NedelenPlanOpfakja_Aktivnosti;
import com.nikola.web3ednevnikbackend.repository.classesAndEnrolmentRepository.NastavnikZapisuvaAktivnostZaNedelen_PlanRepository;
import com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository.AktivnostZa_NedelenPlanRepository;
import com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository.NedelenPlanOpfakjaAktivnostiRepository;
import com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository.NedelenPlanRepository;
import com.nikola.web3ednevnikbackend.service.subjects.PredmetService;
import com.nikola.web3ednevnikbackend.service.weeklyPlansAndActivities.AktivnostZa_NedelenPlanService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class AktivnostZa_NedelenPlanServiceImpl implements AktivnostZa_NedelenPlanService {
    private final AktivnostZa_NedelenPlanRepository aktivnostZaNedelenPlanRepository;
    private final NedelenPlanRepository nedelenPlanRepository;
    private final NedelenPlanOpfakjaAktivnostiRepository nedelenPlanOpfakjaAktivnostiRepository;
    private final NastavnikZapisuvaAktivnostZaNedelen_PlanRepository nastavnikZapisuvaAktivnostZaNedelenPlanRepository;
    private final PredmetService predmetService;

    public AktivnostZa_NedelenPlanServiceImpl(AktivnostZa_NedelenPlanRepository aktivnostZaNedelenPlanRepository, NedelenPlanRepository nedelenPlanRepository, NedelenPlanOpfakjaAktivnostiRepository nedelenPlanOpfakjaAktivnostiRepository, NastavnikZapisuvaAktivnostZaNedelen_PlanRepository nastavnikZapisuvaAktivnostZaNedelenPlanRepository, PredmetService predmetService) {
        this.aktivnostZaNedelenPlanRepository = aktivnostZaNedelenPlanRepository;
        this.nedelenPlanRepository = nedelenPlanRepository;
        this.nedelenPlanOpfakjaAktivnostiRepository = nedelenPlanOpfakjaAktivnostiRepository;
        this.nastavnikZapisuvaAktivnostZaNedelenPlanRepository = nastavnikZapisuvaAktivnostZaNedelenPlanRepository;
        this.predmetService = predmetService;
    }

    @Override
    public List<AktivnostZaNedelenPlanResponseDTO> getAllAktivnostiZa_NedelenPlan() {
        return this.aktivnostZaNedelenPlanRepository.findAllAktivnostiZaNedelenPlan();
    }

    @Override
    public AktivnostZaNedelenPlanResponseDTO getAktivnostZaNedelenPlanById(UUID id) {
        if(id == null) {
            throw new IllegalArgumentException("Invalid Aktivnost za nedelen plan Id");
        }
        return this.aktivnostZaNedelenPlanRepository.findAktivnostZa_NedelenPlanByid(id);
    }

    @Override
    public AktivnostZaNedelenPlanResponseDTO createAktivnostZa_NedelenPlan(AktivnostZaNedelenPlanRequestDTO aktivnostZaNedelenPlanRequestDTO) {
      if(aktivnostZaNedelenPlanRequestDTO.getNaslov() == null || aktivnostZaNedelenPlanRequestDTO.getNaslov().isEmpty() ||
        aktivnostZaNedelenPlanRequestDTO.getOpis() == null || aktivnostZaNedelenPlanRequestDTO.getOpis().isEmpty() ||
              aktivnostZaNedelenPlanRequestDTO.getDenVoNedelata() == null || aktivnostZaNedelenPlanRequestDTO.getDenVoNedelata().isEmpty()
      ){
          throw new IllegalArgumentException("Invalid aktivnost za nedelen plan params");
      }

        PredmetResponseDTO predmetResponseDTO = this.predmetService.getPredmetById(aktivnostZaNedelenPlanRequestDTO.getPredmet_id());
      if(predmetResponseDTO == null) {
          throw new IllegalArgumentException("Predmet not found");
      }
     UUID aktivnostId = this.aktivnostZaNedelenPlanRepository.createAktivnostZa_NedelenPlanAndReturnId(aktivnostZaNedelenPlanRequestDTO.getNaslov(),
              aktivnostZaNedelenPlanRequestDTO.getOpis(), true,aktivnostZaNedelenPlanRequestDTO.getDenVoNedelata(), predmetResponseDTO.getId()
              );

      AktivnostZaNedelenPlanResponseDTO aktivnostZaNedelenPlanResponseDTO = this.aktivnostZaNedelenPlanRepository.findAktivnostZa_NedelenPlanByid(aktivnostId);
      return aktivnostZaNedelenPlanResponseDTO;
    }

    @Override
    public void addAktivnostZaNedelenPlanToNedelenPlan(UUID nedelenPlanId, UUID aktivnostId) {


        Authentication auth = SecurityContextHolder.getContext().getAuthentication();


        CustomUserDetails user = (CustomUserDetails) auth.getPrincipal();
        UUID teacherId = user.getId();


        if (nedelenPlanId == null || aktivnostId == null) {
            throw new IllegalArgumentException("IDs cannot be null.");
        }


        NedelenPlanResponseDTO plan = nedelenPlanRepository.findNedelnenPlanById(nedelenPlanId);
        if (plan == null) {
            throw new IllegalArgumentException("Weekly Plan does not exist.");
        }
        if (!plan.getActive()) {
            throw new IllegalStateException("Weekly Plan is inactive.");
        }


        AktivnostZaNedelenPlanResponseDTO aktivnost =
                aktivnostZaNedelenPlanRepository.findAktivnostZa_NedelenPlanByid(aktivnostId);

        if (aktivnost == null) {
            throw new IllegalArgumentException("Activity does not exist.");
        }
        if (!aktivnost.getActive()) {
            throw new IllegalStateException("Activity is inactive.");
        }

        NedelenPlanOpfakja_Aktivnosti existing =
                nedelenPlanOpfakjaAktivnostiRepository
                        .findNedelenPlanAktivnostiInNedelenPlan(nedelenPlanId, aktivnostId);

        if (existing != null) {
            throw new IllegalArgumentException("Activity already added to Weekly Plan.");
        }

        nedelenPlanOpfakjaAktivnostiRepository.attachAktivnostToPlan(nedelenPlanId, aktivnostId);
        nastavnikZapisuvaAktivnostZaNedelenPlanRepository
                .zapisiAktivnostZaNedelenPlan(teacherId, aktivnostId);
    }
}
