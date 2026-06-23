package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.UcenikResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Ucenik;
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
public interface UcenikRepository extends JpaRepository<Ucenik, UUID> {


    @Query(nativeQuery = true, value = "SELECT u.id, k.e_posta, k.ime, k.prezime, k.pol, k.adresa, u.mestoNa_ragjanje, u.mobilen_telefon, u.datumNa_ragjanje, u.staratel_id,  u.uciVoKlas_id, k.kreiranOd_id, u.active FROM Ucenik u JOIN Korisnik k ON u.id = k.id WHERE k.active = true and u.active = true")
    List<UcenikResponseDTO> findAllActiveUcenici();

    @Query(nativeQuery = true, value = "SELECT u.id, k.e_posta, k.ime, k.prezime, k.pol, k.adresa, u.mestoNa_ragjanje, u.mobilen_telefon, u.datumNa_ragjanje, u.staratel_id,  u.uciVoKlas_id, k.kreiranOd_id, u.active FROM Ucenik u JOIN Korisnik k ON u.id = k.id;")
    List<UcenikResponseDTO> findAllUcenici();

    @Query(nativeQuery = true, value = "SELECT u.id, k.e_posta, k.ime, k.prezime, k.pol, k.adresa, u.mestoNa_ragjanje, u.mobilen_telefon, u.datumNa_ragjanje, u.staratel_id,  u.uciVoKlas_id, k.kreiranOd_id, u.active FROM Ucenik u JOIN Korisnik k ON u.id = k.id WHERE u.id = :id")
    UcenikResponseDTO findUcenikById(UUID id);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Ucenik (id, mestoNa_ragjanje, mobilen_telefon, datumNa_ragjanje, staratel_id, active) VALUES (:id, :mestoNaRagjanje, :mobilenTelefon, :datumNaRagjanje, :staretelId, :active)", nativeQuery = true)
    void createUcenik(
            @Param("id") UUID id,
            @Param("mestoNaRagjanje") String mestoNaRagjanje,
            @Param("mobilenTelefon") String mobilenTelefon,
            @Param("datumNaRagjanje") LocalDate datumNaRagjanje,
            @Param("staretelId") UUID staretelId,

            @Param("active") Boolean active
    );

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE Ucenik SET active = false WHERE id = :id")
    void removeUcenikRoleButKeepHisRecords(UUID id);

    @Query(nativeQuery = true, value = "SELECT k.id, k.e_posta, k.ime, k.prezime, k.pol, k.adresa, u.mestoNa_ragjanje, u.mobilen_telefon, u.datumNa_ragjanje, u.staratel_id, u.uciVoKlas_id, k.kreiranOd_id, k.active FROM Ucenik u JOIN Korisnik k ON u.id = k.id WHERE u.uciVoKlas_id = :classId AND u.active = true AND k.active = true")
    List<UcenikResponseDTO> findAllStudentsByClassId(@Param("classId") UUID classId);


    @Modifying
    @Transactional
    @Query(value = "UPDATE Ucenik SET uciVoKlas_id = :classId WHERE id = :studentId", nativeQuery = true)
    void updateStudentClass(@Param("studentId") UUID studentId,
                            @Param("classId") UUID classId);

    @Query(nativeQuery = true, value = "SELECT k.id, k.e_posta, k.ime, k.prezime, k.pol, k.adresa, u.mestoNa_ragjanje, u.mobilen_telefon, u.datumNa_ragjanje, u.staratel_id, u.uciVoKlas_id, k.kreiranOd_id, k.active FROM Ucenik u JOIN Korisnik k ON u.id = k.id WHERE u.uciVoKlas_id = :classId AND u.active = true")
    List<UcenikResponseDTO> getAllUceniciByKlasId(UUID classId);

    @Modifying
    @Transactional
    @Query(value = "UPDATE Ucenik SET active = :newStatus WHERE id = :ucenikId", nativeQuery = true)
    void updateActiveStatus(@Param("ucenikId") UUID id, @Param("newStatus") boolean newStatus);

    @Query(value = "SELECT active FROM Ucenik WHERE id = :ucenikId", nativeQuery = true)
    Boolean findActiveStatus(@Param("ucenikId") UUID id);

    @Query(nativeQuery = true, value = "SELECT u.id, k.e_posta, k.ime, k.prezime, k.pol, k.adresa, u.mestoNa_ragjanje, u.mobilen_telefon, u.datumNa_ragjanje, u.staratel_id,  u.uciVoKlas_id, k.kreiranOd_id, u.active FROM Ucenik u JOIN Korisnik k ON u.id = k.id WHERE u.staratel_id = CAST(:parentId AS UUID)")
    List<UcenikResponseDTO> getUcenikByParentId(UUID parentId);
}
