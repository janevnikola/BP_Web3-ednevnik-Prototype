package com.nikola.web3ednevnikbackend.repository.subjectsAndTeachersRepository;

import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.KlasSlusa_Predmet;
import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.Predmet;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface KlasSlusa_PredmetRepository extends JpaRepository<KlasSlusa_Predmet, UUID> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value =
            "INSERT INTO KlasSlusa_Predmet (klas_id, predmet_Id) VALUES (:klasId, :predmetId)")
    void dodadiPredmetZaSlusanjeZaKlas(@Param("klasId") UUID klasId, @Param("predmetId") UUID predmetId);


    @Query(nativeQuery = true, value =
            "SELECT p.* FROM Predmet p JOIN KlasSlusa_Predmet ksp ON p.id = ksp.predmet_Id WHERE ksp.klas_id = :klasId")
    List<Predmet> findAllSubjectsByKlasId(@Param("klasId") UUID klasId);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM KlasSlusa_Predmet WHERE klas_id = :klasId AND predmet_Id = :predmetId")
    void otstraniPredmetZaSlusanjeOdKlas(@Param("klasId") UUID klasId, @Param("predmetId") UUID predmetId);
}
