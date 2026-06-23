package com.nikola.web3ednevnikbackend.repository.classesAndEnrolmentRepository;

import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.NastavnikZapisuvaAktivnostZaNedelen_Plan;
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
public interface NastavnikZapisuvaAktivnostZaNedelen_PlanRepository extends JpaRepository<NastavnikZapisuvaAktivnostZaNedelen_Plan, NastavnikZapisuvaAktivnostZaNedelen_Plan.NastavnikZapisuvaAktivnostZaNedelenPlan_Id> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value ="INSERT INTO NastavnikZapisuvaAktivnostZaNedelen_Plan  (nastavnik_Id , aktivnostZaNedelenPlan_Id) VALUES (:teacherId, :activityId)")
    void zapisiAktivnostZaNedelenPlan(@Param("teacherId") UUID teacherId, @Param("activityId") UUID activityId);


    @Query(nativeQuery = true, value = "SELECT a.* FROM AktivnostZa_NedelenPlan a JOIN NastavnikZapisuvaAktivnostZaNedelen_Plan link ON a.id = link.aktivnostZaNedelenPlan_Id WHERE link.nastavnik_Id  = :teacherId")
    List<AktivnostZa_NedelenPlan> najdiGiSiteAktivnostiSporedTeacherId(@Param("teacherId") UUID teacherId);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM NastavnikZapisuvaAktivnostZaNedelen_Plan  WHERE nastavnik_Id  = :teacherId AND aktivnostZaNedelenPlan_Id = :activityId")
    void izbrisiAktivnostZaNedelenPlanOdNastavnik(@Param("teacherId") UUID teacherId, @Param("activityId") UUID activityId);
}
