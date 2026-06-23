package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.NastavnikResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface NastavnikRepository extends JpaRepository<Nastavnik, UUID> {

    @Query(nativeQuery = true, value = "SELECT na.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, na.active FROM Nastavnik na JOIN Korisnik ko ON na.id = ko.id WHERE ko.active = true AND na.active = true")
    List<NastavnikResponseDTO> findAllActiveNastavnici();

    @Query(nativeQuery = true, value = "SELECT na.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, na.active FROM Nastavnik na JOIN Korisnik ko ON na.id = ko.id")
    List<NastavnikResponseDTO> findAllNastavnici();

    @Query(nativeQuery = true, value ="SELECT na.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, na.active FROM Nastavnik na JOIN Korisnik ko ON na.id = ko.id WHERE na.id = :id")
    NastavnikResponseDTO findNastavnikById(UUID id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value ="INSERT INTO Nastavnik (id, active) VALUES (:id, :active)")
    void createNastavnik(@Param("id") UUID id, @Param("active") Boolean active);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value="UPDATE Nastavnik SET active = false WHERE id = :id")
    void deleteNastavnikByIdButKeepHisRecord(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE Nastavnik SET active = :newStatus WHERE id = :nastavnikId", nativeQuery = true)
    void updateActiveStatus(@Param("nastavnikId") UUID id, @Param("newStatus") boolean newStatus);

    @Query(value = "SELECT active FROM Nastavnik WHERE id = :nastavnikId", nativeQuery = true)
    Boolean findActiveStatus(@Param("nastavnikId") UUID id);
}
