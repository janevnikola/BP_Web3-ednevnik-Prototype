package com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository;

import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities.Nedelen_Plan;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface NedelenPlanRepository extends JpaRepository<Nedelen_Plan, UUID> {

    @Query(nativeQuery = true, value="SELECT np.id, np.datum_Od, np.datum_Do, np.sledenOdKlas_Id, np.active FROM Nedelen_Plan np")
    List<NedelenPlanResponseDTO> findAllNedelniPlanovi();

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Nedelen_Plan (datum_Od, datum_Do, sledenOdKlas_Id, active) VALUES (:datumOd, :datumDo, :sledenOdKlas_Id, :active)")
    void createNedelenPlan(@Param("datumOd") LocalDate datumOd,
                           @Param("datumDo") LocalDate datumDo,
                           @Param("sledenOdKlas_Id") UUID sledenOdKlas_Id,
                           @Param("active") Boolean active);


    @Query(nativeQuery = true, value = "SELECT np.id, np.datum_Od, np.datum_Do, np.sledenOdKlas_Id, np.active FROM Nedelen_Plan np WHERE np.id = :nedelenPlanId")
    NedelenPlanResponseDTO findNedelnenPlanById(@Param("nedelenPlanId") UUID nedelenPlanId);


    @Query(nativeQuery = true, value = "SELECT np.id, np.datum_Od, np.datum_Do, np.sledenOdKlas_Id, np.active FROM Nedelen_Plan np WHERE np.sledenOdKlas_Id = :sledenOdKlas_Id")
    NedelenPlanResponseDTO findNedelenPlanBySledenOdKlas(@Param("sledenOdKlas_Id") UUID sledenOdKlas_Id);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE Nedelen_Plan SET active = false WHERE id = :id")
    void deleteNedelenPlanById(@Param("id") UUID id);

    @Query(nativeQuery = true, value="SELECT a.id, a.naslov, a.opis,a.active, a.denvo_nedelata,predmet_id  FROM aktivnostza_nedelenplan a JOIN nedelenplanopfakja_aktivnosti npa  ON npa.aktivnostzanedelenplan_id = a.id WHERE npa.nedelenplan_id = :nedelenPlanId AND a.active = true")
    List<AktivnostZaNedelenPlanResponseDTO> findAktivnostiByNedelenPlanId(@Param("nedelenPlanId") UUID nedelenPlanId);
}
