package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Klasen_Rakovoditel;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface Klasen_RakovoditelRepository extends JpaRepository<Klasen_Rakovoditel,UUID> {
    @Query(nativeQuery = true, value = "SELECT kr.id, ko.e_posta,  ko.ime, ko.prezime, ko.pol, ko.adresa, ko.kreiranOd_Id, kr.active FROM Klasen_Rakovoditel kr JOIN Korisnik ko ON kr.id = ko.id WHERE kr.active = true AND ko.active = true")
    List<KlasenRakovoditelResponseDTO> findAllActiveKlasenRakovoditeli();

    @Query(nativeQuery = true, value = "SELECT kr.id, ko.e_posta,  ko.ime, ko.prezime, ko.pol, ko.adresa, ko.kreiranOd_Id, kr.active FROM Klasen_Rakovoditel kr JOIN Korisnik ko ON kr.id = ko.id")
    List<KlasenRakovoditelResponseDTO> findAllKlasenRakovoditeli();


    @Query(nativeQuery = true, value ="SELECT kr.id, ko.e_posta,  ko.ime, ko.prezime, ko.pol, ko.adresa, ko.kreiranOd_Id, kr.active FROM Klasen_Rakovoditel kr JOIN Korisnik ko ON kr.id = ko.id WHERE kr.id = :id")
    KlasenRakovoditelResponseDTO findKlasenRakovoditeliById(UUID id);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Klasen_Rakovoditel (id, active) VALUES (:id, :active)", nativeQuery = true)
    void createKlasenRakovoditel(@Param("id") UUID id, @Param("active") Boolean active);
    @Modifying
    @Transactional
    @Query(nativeQuery = true, value="UPDATE Klasen_Rakovoditel SET active = false WHERE id = :id")
    void removeKlasenRakovoditelRole(@Param("id") UUID id);


    @Modifying
    @Transactional
    @Query(value = "UPDATE Klasen_Rakovoditel SET active = :newStatus WHERE id = :klasenRakovoditelId", nativeQuery = true)
    void updateActiveStatus(@Param("klasenRakovoditelId") UUID id, @Param("newStatus") boolean newStatus);

    @Query(value = "SELECT active FROM Klasen_Rakovoditel WHERE id = :klasenRakovoditelId", nativeQuery = true)
    Boolean findActiveStatus(@Param("klasenRakovoditelId") UUID id);
}
