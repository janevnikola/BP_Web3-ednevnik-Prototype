package com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository;

import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities.AktivnostZa_NedelenPlan;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AktivnostZa_NedelenPlanRepository extends JpaRepository<AktivnostZa_NedelenPlan, UUID> {

    @Query(nativeQuery = true, value = "SELECT aznp.id, aznp.naslov, aznp.opis, aznp.active, aznp.denVo_Nedelata, aznp.predmet_id FROM AktivnostZa_NedelenPlan aznp")
    List<AktivnostZaNedelenPlanResponseDTO> findAllAktivnostiZaNedelenPlan();


    @Query(nativeQuery = true, value = "SELECT aznp.id, aznp.naslov, aznp.opis, aznp.active, aznp.denVo_Nedelata, aznp.predmet_id FROM AktivnostZa_NedelenPlan aznp WHERE aznp.id = :id")
    AktivnostZaNedelenPlanResponseDTO findAktivnostZa_NedelenPlanByid(@Param("id") UUID id);


    @Query(nativeQuery = true, value = "INSERT INTO AktivnostZa_NedelenPlan (naslov, opis, active, denVo_Nedelata, predmet_id) VALUES (:naslov,:opis,:active,:denVo_Nedelata, :predmet_id)")
    void createAktivnostZa_NedelenPlan(@Param("naslov") String naslov,
                                       @Param("opis") String opis,
                                       @Param("active") Boolean active,
                                       @Param("denVo_Nedelata") String denVo_Nedelata,
                                       @Param("predmet_id") UUID predmet_id
    );

    @Query(nativeQuery = true, value = "INSERT INTO AktivnostZa_NedelenPlan (naslov, opis,active, denVo_Nedelata, predmet_id) VALUES (:naslov,:opis,:active,:denVo_Nedelata, :predmet_id) RETURNING id")
    UUID createAktivnostZa_NedelenPlanAndReturnId(@Param("naslov") String naslov,
                                                  @Param("opis") String opis,
                                                  @Param("active") Boolean active,
                                                  @Param("denVo_Nedelata") String denVo_Nedelata,
                                                  @Param("predmet_id") UUID predmet_id
    );

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE AktivnostZa_NedelenPlan SET active = false WHERE id = :id")
    void deleteAktivnostZa_NedelenPlanById(@Param("id") UUID id);
}
