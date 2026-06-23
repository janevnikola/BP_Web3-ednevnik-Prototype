package com.nikola.web3ednevnikbackend.dto.weeklyplans.mappers;

import com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities.Nedelen_Plan;
import org.springframework.stereotype.Component;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanRequestDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanResponseDTO;

@Component
public class Nedelen_PlanMapper {
    public Nedelen_Plan toEntity(NedelenPlanRequestDTO dto) {
        Nedelen_Plan plan = new Nedelen_Plan();
        plan.setDatumOd(dto.getDatumOd());
        plan.setDatumDo(dto.getDatumDo());
        plan.setActive(true);
        return plan;
    }

    // ENTITY → DTO
    public NedelenPlanResponseDTO toResponseDTO(Nedelen_Plan plan) {
        return new NedelenPlanResponseDTO(
                plan.getId(),
                plan.getDatumOd(),
                plan.getDatumDo(),
                plan.getSledenOdKlas() != null ? plan.getSledenOdKlas().getId() : null,
                plan.getActive()
        );

    }
}
