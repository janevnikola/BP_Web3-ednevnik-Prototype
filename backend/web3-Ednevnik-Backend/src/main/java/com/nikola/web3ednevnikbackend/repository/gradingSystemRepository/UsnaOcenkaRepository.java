package com.nikola.web3ednevnikbackend.repository.gradingSystemRepository;

import com.nikola.web3ednevnikbackend.model.enums.VidUsnoIsprasuvanje;
import com.nikola.web3ednevnikbackend.model.gradingSystem.Usna_Ocenka;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface UsnaOcenkaRepository extends JpaRepository<Usna_Ocenka, UUID> {


    @Query(nativeQuery = true, value = "SELECT uo.*, o.ocenka, o.datum, o.zabeleska, o.vnesena_Od FROM Usna_Ocenka uo JOIN Ocenka o ON uo.id = o.id  WHERE uo.id = :id")
    Optional<Usna_Ocenka> findUsnaOcenkaById(@Param("id") UUID id);


    @Query(nativeQuery = true, value = "SELECT uo.*, o.ocenka, o.datum FROM Usna_Ocenka uo JOIN Ocenka o ON uo.id = o.id WHERE o.dobienaZaUcenikot_Id = :ucenikId")
    List<Usna_Ocenka> findAllByUcenikId(@Param("ucenikId") UUID ucenikId);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM Ocenka WHERE id = :id")
    void deletePismenaOcenkaById(@Param("id") UUID id);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Usna_Ocenka (id, tema, osvoeni_poeni, max_poeni, vid_isprasuvanje) VALUES( :id,:tema, :osvoeni_poeni, :max_poeni, :vid_isprasuvanje)")
    void insertUsnaOcenka(
            @Param("id") UUID id,
            @Param("tema") String tema,
            @Param("osvoeni_poeni") Integer osvoeniPoeni,
            @Param("max_poeni") Integer maxPoeni,
            @Param("vid_isprasuvanje") String vidUsnoIsprasuvanje
    );
    @Query(nativeQuery = true, value = "SELECT id FROM Usna_Ocenka WHERE tema = :tema AND osvoeni_poeni = :osvoeni_poeni AND max_poeni = :max_poeni")
    UUID getUsna_OcenkaByTema(@Param("tema") String tema, @Param("osvoeni_poeni") Integer osvoeni_poeni, @Param("max_poeni")Integer max_poeni);
}
