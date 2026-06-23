package com.nikola.web3ednevnikbackend.repository.subjectsAndTeachersRepository;

import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.NastavnikGoPredava_Predmetot;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NastavnikGoPredava_PredmetotRepository extends JpaRepository<NastavnikGoPredava_Predmetot, UUID> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO NastavnikGoPredava_Predmetot (nastavnik_Id, predmet_Id) VALUES (:nastavnikId, :predmetId)")
    void assignTeacherToSubject(@Param("nastavnikId") UUID nastavnikId, @Param("predmetId") UUID predmetId);


    @Query(nativeQuery = true, value = "SELECT p.* FROM Predmet p JOIN NastavnikGoPredava_Predmetot ngp ON p.id = ngp.predmet_Id WHERE ngp.nastavnik_Id = :nastavnikId")
    List<Object[]> findAllSubjectsByTeacher(@Param("nastavnikId") UUID nastavnikId);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM NastavnikGoPredava_Predmetot WHERE nastavnik_Id = :nastavnikId AND predmet_Id = :predmetId")
    void unassignTeacherFromSubject(@Param("nastavnikId") UUID nastavnikId, @Param("predmetId") UUID predmetId);
}
