package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.RoditelResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Roditel;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RoditelRepository extends JpaRepository<Roditel, UUID> {

    @Query(nativeQuery = true, value = "SELECT ro.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, ro.metamusk_adresa, ro.active FROM Roditel ro JOIN Korisnik ko ON ro.id = ko.id WHERE ko.active = true AND ro.active = true ORDER BY ko.prezime, ko.ime ")
    List<RoditelResponseDTO> findAllActiveRoditeli();

    @Query(nativeQuery = true, value = "SELECT ro.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, ro.metamusk_adresa, ro.active FROM Roditel ro JOIN Korisnik ko ON ro.id = ko.id ORDER BY ko.prezime, ko.ime ")
    List<RoditelResponseDTO> findAllRoditeli();

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Roditel (id, active,metamusk_adresa) VALUES (:id, :active ,:metamask)")
    void createRoditel(@Param("id") UUID id, @Param("active") Boolean active, @Param("metamask") String metamask);

    @Query(nativeQuery = true, value = "SELECT ro.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, ro.metamusk_adresa, ro.active FROM Roditel ro JOIN Korisnik ko ON ro.id = ko.id WHERE ro.id = :id")
    RoditelResponseDTO findRoditelById(@Param("id") UUID id);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE Roditel SET metamusk_adresa = :newAddress WHERE id = :id")
    void updateWalletAddress(@Param("id") UUID id, @Param("newAddress") String newAddress);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE Roditel SET active = false WHERE id = :id")
    void deleteRoditelButKeepRecords(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE Roditel SET active = :newStatus WHERE id = :roditelId", nativeQuery = true)
    void updateActiveStatus(@Param("roditelId") UUID id, @Param("newStatus") boolean newStatus);

    @Query(value = "SELECT active FROM Roditel WHERE id = :roditelId", nativeQuery = true)
    Boolean findActiveStatus(@Param("roditelId") UUID id);
}
