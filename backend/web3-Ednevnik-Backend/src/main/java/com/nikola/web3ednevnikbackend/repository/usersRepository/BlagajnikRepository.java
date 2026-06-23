package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.BlagajnikResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Blagajnik;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface BlagajnikRepository extends JpaRepository<Blagajnik, UUID> {


    @Query(nativeQuery = true, value = "SELECT bl.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, bl.metamusk_adresa, bl.active FROM Blagajnik bl JOIN Korisnik ko ON bl.id = ko.id WHERE bl.active = true AND ko.active = true")
    List<BlagajnikResponseDTO> findAllActiveBlagajnici();
    @Query(nativeQuery = true, value = "SELECT bl.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, bl.metamusk_adresa, bl.active FROM Blagajnik bl JOIN Korisnik ko ON bl.id = ko.id")
    List<BlagajnikResponseDTO> findAllBlagajnici();


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value ="INSERT INTO Blagajnik (id, metamusk_adresa, active) VALUES (:id,:metamusk_adresa, :active)")
    void createBlagajnik(@Param("id") UUID id,@Param("metamusk_adresa")String metamusk_adresa, @Param("active") Boolean active);

    @Query(nativeQuery = true, value = "SELECT bl.id, ko.e_posta, ko.ime, ko.prezime, ko.pol, ko.adresa,  ko.kreiranOd_Id, bl.metamusk_adresa, bl.active FROM Blagajnik bl JOIN Korisnik ko ON bl.id = ko.id WHERE bl.id =:id")
    BlagajnikResponseDTO findBlagajnikById(UUID id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value ="UPDATE Blagajnik SET metamusk_adresa = :newAddress WHERE id = :id")
    void updateWalletAddress(@Param("id") UUID id, @Param("newAddress") String newAddress);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value="UPDATE Blagajnik SET active = false WHERE id = :id")
    void deleteBlagajnikByIdButKeepHisRecord(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE Blagajnik SET active = :newStatus WHERE id = :blagajnikId", nativeQuery = true)
    void updateActiveStatus(@Param("blagajnikId") UUID id, @Param("newStatus") boolean newStatus);

    @Query(value = "SELECT active FROM Blagajnik WHERE id = :blagajnikId", nativeQuery = true)
    Boolean findActiveStatus(@Param("blagajnikId") UUID id);
}
