package com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository;

import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities.NedelenPlanOpfakja_Aktivnosti;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NedelenPlanOpfakjaAktivnostiRepository extends JpaRepository<NedelenPlanOpfakja_Aktivnosti, UUID> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO NedelenPlanOpfakja_Aktivnosti (nedelenPlan_Id, aktivnostZaNedelenPlan_Id) VALUES (:planId, :aktivnostId)")
    void attachAktivnostToPlan(@Param("planId") UUID planId,
                               @Param("aktivnostId") UUID aktivnostId);


    @Query(nativeQuery = true, value = "SELECT a.id, a.naslov, a.opis,a.active, a.denVo_Nedelata,predmet_id FROM AktivnostZa_NedelenPlan a JOIN NedelenPlanOpfakja_Aktivnosti npa ON a.id = npa.aktivnostZaNedelenPlan_Id  WHERE npa.nedelenPlan_Id = :nedelenPlanId")
    List<AktivnostZaNedelenPlanResponseDTO> findActivitiesByNedelenPlanId(
            @Param("nedelenPlanId") UUID nedelenPlanId
    );


    @Query(nativeQuery = true, value = "SELECT nedelenPlan_Id, aktivnostZaNedelenPlan_Id FROM NedelenPlanOpfakja_Aktivnosti WHERE nedelenPlan_Id = :nedelenPlan_Id AND aktivnostZaNedelenPlan_Id = :aktivnostZaNedelenPlan_Id")
    NedelenPlanOpfakja_Aktivnosti findNedelenPlanAktivnostiInNedelenPlan(UUID nedelenPlan_Id, UUID aktivnostZaNedelenPlan_Id);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM NedelenPlanOpfakja_Aktivnosti WHERE nedelenPlan_Id = :planId AND aktivnostZaNedelenPlan_Id = :aktivnostId")
    void removeAktivnostFromPlan(@Param("planId") UUID planId,
                                 @Param("aktivnostId") UUID aktivnostId);
}
