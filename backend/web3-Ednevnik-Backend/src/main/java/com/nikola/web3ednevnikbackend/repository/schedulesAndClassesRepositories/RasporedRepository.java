package com.nikola.web3ednevnikbackend.repository.schedulesAndClassesRepositories;

import com.nikola.web3ednevnikbackend.dto.schedules.RasporedResponseDTO;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.Raspored;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RasporedRepository extends JpaRepository<Raspored, UUID> {

    @Query(nativeQuery = true, value = "SELECT r.id, r.naslov, r.tip,r.izgotvenOd_Id, r.active FROM Raspored r")
    List<RasporedResponseDTO> findAllRasporedi();


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Raspored (naslov, tip, izgotvenOd_Id, active) VALUES (:naslov, :tip, :adminId, :active)")
    void createRaspored(@Param("naslov") String naslov,
                        @Param("tip") String tip,
                        @Param("adminId") UUID adminId,
                        @Param("active") Boolean active);


    @Query(nativeQuery = true, value = "SELECT id FROM Raspored WHERE naslov = :naslov AND tip = :tip AND izgotvenOd_Id = :adminId ORDER BY id DESC LIMIT 1")
    UUID findRasporedByParams(@Param("naslov") String naslov,
                              @Param("tip") String tip,
                              @Param("adminId") UUID adminId);

    @Query(nativeQuery = true, value = "SELECT r.id, r.naslov, r.tip, r.izgotvenOd_Id, r.active FROM Raspored r WHERE id= :id")
    RasporedResponseDTO findRasporedById(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE Raspored SET active = false WHERE id = :id")
    void deleteRasporedById(@Param("id") UUID id);
}
