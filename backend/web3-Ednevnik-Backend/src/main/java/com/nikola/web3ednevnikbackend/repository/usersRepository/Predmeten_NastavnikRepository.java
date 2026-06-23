package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.PredmetenNastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Predmeten_Nastavnik;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface Predmeten_NastavnikRepository extends JpaRepository<Predmeten_Nastavnik, UUID> {

    @Query(nativeQuery = true, value = "SELECT pn.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa, ko.kreiranOd_Id, pn.active FROM Predmeten_Nastavnik pn JOIN Korisnik ko ON pn.id = ko.id WHERE pn.active = true AND ko.active = true")
    List<PredmetenNastavnikResponseDTO> findAllActivePredmetniNastavnici();

    @Query(nativeQuery = true, value = "SELECT pn.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa, ko.kreiranOd_Id, pn.active FROM Predmeten_Nastavnik pn JOIN Korisnik ko ON pn.id = ko.id")
    List<PredmetenNastavnikResponseDTO> findAllPredmetniNastavnici();


    @Query(nativeQuery = true, value = "SELECT pn.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa, ko.kreiranOd_Id, pn.active FROM Predmeten_Nastavnik pn JOIN Korisnik ko ON pn.id = ko.id WHERE pn.id = :id")
    PredmetenNastavnikResponseDTO findPredmeten_NastavnikById(UUID id);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Predmeten_Nastavnik (id, active) VALUES (:id, :active)", nativeQuery = true)
    void createPredmetenNastavnik(@Param("id") UUID id, @Param("active") Boolean active);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE Predmeten_Nastavnik SET active = false WHERE id = :id")
    void removePredmetenNastavnikRoleById(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE Predmeten_Nastavnik SET active = :newStatus WHERE id = :predmetenNastavnikId", nativeQuery = true)
    void updateActiveStatus(@Param("predmetenNastavnikId") UUID id, @Param("newStatus") boolean newStatus);

    @Query(value = "SELECT active FROM Predmeten_Nastavnik WHERE id = :predmetenNastavnikId", nativeQuery = true)
    Boolean findActiveStatus(@Param("predmetenNastavnikId") UUID id);

    @Query(nativeQuery = true, value = "SELECT DISTINCT k.* FROM Klas k JOIN KlasSlusa_Predmet ksp ON k.id = ksp.klas_Id JOIN NastavnikGoPredava_Predmetot ngp ON ksp.predmet_Id = ngp.predmet_Id WHERE ngp.nastavnik_Id = :nastavnikId AND k.active = true")
    List<KlasResponseDTO> getKlasoviActive(UUID nastavnikId);
}
