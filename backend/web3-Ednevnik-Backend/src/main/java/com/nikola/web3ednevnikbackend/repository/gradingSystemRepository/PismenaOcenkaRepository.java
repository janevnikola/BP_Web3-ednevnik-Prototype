package com.nikola.web3ednevnikbackend.repository.gradingSystemRepository;

import com.nikola.web3ednevnikbackend.model.gradingSystem.Pismena_Ocenka;
import com.nikola.web3ednevnikbackend.model.gradingSystem.Usna_Ocenka;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface PismenaOcenkaRepository extends JpaRepository<Usna_Ocenka, UUID> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Pismena_Ocenka (id, tema, osvoeni_poeni, max_poeni, vid) VALUES (:id, :tema, :osvoeni, :max, :vid)")
    void createPismenaOcenka(@Param("id") UUID id,
                             @Param("tema") String tema,
                             @Param("osvoeni") Integer osvoeni,
                             @Param("max") Integer max,
                             @Param("vid") String vid);

    @Query(nativeQuery = true, value = "SELECT po.*, o.ocenka, o.datum, o.zabeleska, o.vnesena_Od FROM Pismena_Ocenka po JOIN Ocenka o ON po.id = o.id WHERE po.id = :id")
    Optional<Pismena_Ocenka> findPismenaOcenkaById(@Param("id") UUID id);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM Ocenka WHERE id = :id")
    void deleteUsnaOcenkaById(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Pismena_Ocenka (id, tema, osvoeni_poeni, max_poeni, vid) VALUES( :id,:tema, :osvoeni_poeni, :max_poeni, :vid)")
    void insertPismenaOcenka(
            @Param("id") UUID id,
            @Param("tema") String tema,
            @Param("osvoeni_poeni") Integer osvoeniPoeni,
            @Param("max_poeni") Integer maxPoeni,
            @Param("vid") String vid
    );
}
