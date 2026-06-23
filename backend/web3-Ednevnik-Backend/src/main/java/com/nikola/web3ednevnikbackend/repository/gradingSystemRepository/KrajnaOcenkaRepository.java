package com.nikola.web3ednevnikbackend.repository.gradingSystemRepository;

import com.nikola.web3ednevnikbackend.model.gradingSystem.Krajna_Ocenka;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface KrajnaOcenkaRepository extends JpaRepository<Krajna_Ocenka, UUID> {
    final OcenkaRepository ocenkaRepository = null;

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Krajna_Ocenka (id, tip) VALUES (:id, :tip)")
    void createKrajnaOcenka(@Param("id") UUID id, @Param("tip") String tip);

    @Query(nativeQuery = true, value="SELECT ko.*, o.ocenka, o.datum, o.zabeleska, o.eZaPredmetot_Id FROM Krajna_Ocenka ko JOIN Ocenka o ON ko.id = o.id WHERE ko.id = :id")
    Optional<Krajna_Ocenka> findKrajnaOcenkaById(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM Ocenka WHERE id = :id")
    void deleteKrajnaOcenkaById(@Param("id") UUID id);


}
