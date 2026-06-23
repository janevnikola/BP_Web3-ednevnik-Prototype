package com.nikola.web3ednevnikbackend.repository.gradingSystemRepository;

import com.nikola.web3ednevnikbackend.dto.gradingSystem.FullUsnaOcenkaResponseDTO;
import com.nikola.web3ednevnikbackend.model.gradingSystem.Ocenka;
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
public interface OcenkaRepository extends JpaRepository<Ocenka, UUID> {


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Ocenka ( ocenka, datum, zabeleska, vnesena_Od, dobienaZaUcenikot_Id, eZaPredmetot_Id, zaAktivnosta_id) VALUES ( :ocenka, :datum, :zabeleska, :nastavnikId, :ucenikId, :predmetId, :aktivnostId)")
    void createOcenka(
            @Param("ocenka") Integer ocenka,
            @Param("datum") LocalDate datum,
            @Param("zabeleska") String zabeleska,
            @Param("nastavnikId") UUID nastavnikId,
            @Param("ucenikId") UUID ucenikId,
            @Param("predmetId") UUID predmetId,
            @Param("aktivnostId") UUID aktivnostId);


    @Query(nativeQuery = true, value = "SELECT * FROM Ocenka WHERE dobienaZaUcenikot_Id = :ucenikId AND eZaPredmetot_Id = :predmetId ORDER BY datum DESC")
    List<Ocenka> findGradesByStudentAndSubject(@Param("ucenikId") UUID ucenikId,
                                               @Param("predmetId") UUID predmetId);

    @Query(nativeQuery = true, value = "SELECT * FROM Ocenka WHERE vnesena_Od = :nastavnikId")
    List<Ocenka> findGradesByTeacher(@Param("nastavnikId") UUID nastavnikId);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM Ocenka WHERE id = :id")
    void deleteOcenkaById(@Param("id") UUID id);

    @Query(nativeQuery = true, value = "SELECT o FROM Ocenka o JOIN FETCH o.eZaPredmetot p WHERE o.dobienaZaUcenikot.id = :ucenikId")
    List<Ocenka> findAllGradesByUcenikId(UUID ucenikId);

    @Query(value = """
            SELECT
                o.id,
                o.ocenka,
                o.datum,
                o.zabeleska,
                o.vnesena_Od,
                o.dobienaZaUcenikot_Id,
                o.eZaPredmetot_Id,
                p.ime AS predmetIme,
                o.zaAktivnosta_id,
                u.tema,
                u.osvoeni_poeni,
                u.max_poeni,
                u.vid_isprasuvanje
            FROM usna_ocenka u
            JOIN ocenka o ON o.id = u.id
            JOIN predmet p ON p.id = o.eZaPredmetot_Id
            """,
            nativeQuery = true)
    List<FullUsnaOcenkaResponseDTO> findAllUsniOcenki();

    @Query(value = """
              SELECT
                                           o.id,
                                           o.ocenka,
                                           o.datum,
                                           o.zabeleska,
                           				o.vnesena_Od,
                           				o.dobienaZaUcenikot_Id,
                                         p.ime AS predmetIme,
                           				o.eZaPredmetot_Id,
                           				o.zaAktivnosta_id,
                                       				 po.tema,
                                           po.osvoeni_poeni,
                                           po.max_poeni,
                                           po.vid
                                       FROM Pismena_Ocenka po
                                       JOIN ocenka o ON o.id = po.id
                                        JOIN predmet p ON p.id = o.eZaPredmetot_Id
            """,
            nativeQuery = true)
    List<FullPismenaOcenkaResponseDTO> findAllPismeniOcenki();

    @Query(value = """
              SELECT
                    o.id,
                   	o.ocenka,
                    o.datum,
                    o.zabeleska,
                   	o.vnesena_Od,
                 	o.dobienaZaUcenikot_Id, 
                    o.eZaPredmetot_Id,
                    p.ime AS predmetIme,
                    k.tip
                    FROM Krajna_Ocenka k
                    JOIN ocenka o ON o.id = k.id
                    JOIN predmet p ON p.id = o.eZaPredmetot_Id
            """,
            nativeQuery = true)
    List<FullListKrajnaOcenkaResponseDTO> findAllKrajniOcenki();


    @Query(value = """
                  SELECT
                            o.id,
                            o.ocenka,
                            o.datum,
                            o.zabeleska,
                            o.vnesena_Od,
                            o.dobienaZaUcenikot_Id,
                            o.eZaPredmetot_Id,
                            p.ime AS predmetIme,
                            o.zaAktivnosta_id,
                            u.tema,
                            u.osvoeni_poeni,
                            u.max_poeni,
                            u.vid_isprasuvanje
                        FROM usna_ocenka u
                        JOIN ocenka o ON o.id = u.id
                        JOIN predmet p ON p.id = o.eZaPredmetot_Id
                	WHERE o.dobienaZaUcenikot_Id = :ucenikId
                   	ORDER BY o.datum DESC
            """, nativeQuery = true)
    List<FullUsnaOcenkaResponseDTO> findUsniZaUcenik(@Param("ucenikId") UUID ucenikId);


    @Query(value = """
               SELECT
               o.id,
               o.ocenka,
               o.datum,
               o.zabeleska,
               o.vnesena_Od,
               o.dobienaZaUcenikot_Id,
               p.ime AS predmetIme,
               o.eZaPredmetot_Id,
               o.zaAktivnosta_id,
               po.tema,
               po.osvoeni_poeni,
               po.max_poeni,
               po.vid
               FROM Pismena_Ocenka po
               JOIN ocenka o ON o.id = po.id
               JOIN predmet p ON p.id = o.eZaPredmetot_Id
               WHERE o.dobienaZaUcenikot_Id = :ucenikId
               ORDER BY o.datum DESC
            """, nativeQuery = true)
    List<FullPismenaOcenkaResponseDTO> findPismeniZaUcenik(@Param("ucenikId") UUID ucenikId);


    @Query(value = """
                 SELECT
                                o.id,
                               	o.ocenka,
                                o.datum,
                                o.zabeleska,
                               	o.vnesena_Od,
                             	o.dobienaZaUcenikot_Id, 
                                o.eZaPredmetot_Id,
                                p.ime AS predmetIme,
                                k.tip
                                FROM Krajna_Ocenka k
                                JOIN ocenka o ON o.id = k.id
                                JOIN predmet p ON p.id = o.eZaPredmetot_Id
                WHERE o.dobienaZaUcenikot_Id = :ucenikId
                ORDER BY o.datum DESC
            """, nativeQuery = true)
    List<FullListKrajnaOcenkaResponseDTO> findKrajniZaUcenik(@Param("ucenikId") UUID ucenikId);

    @Query(nativeQuery = true, value = "SELECT id FROM Ocenka WHERE dobienaZaUcenikot_Id = :ucenikId AND zaAktivnosta_id = :aktivnostId ORDER BY datum DESC LIMIT 1")
    UUID getOcenkaByUcenikAndAktivnost(@Param("ucenikId") UUID dobienaZaUcenikotId, @Param("aktivnostId") UUID zaAktivnostaId);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Ocenka ( id,ocenka, datum, zabeleska, vnesena_Od, dobienaZaUcenikot_Id, eZaPredmetot_Id, zaAktivnosta_id) VALUES (:ocenkaId, :ocenka, :datum, :zabeleska, :nastavnikId, :ucenikId, :predmetId, null)")
    void createOcenkaWithId(
            @Param("ocenkaId") UUID ocenkaId,
            @Param("ocenka") Integer ocenka,
            @Param("datum") LocalDate datum,
            @Param("zabeleska") String zabeleska,
            @Param("nastavnikId") UUID nastavnikId,
            @Param("ucenikId") UUID ucenikId,
            @Param("predmetId") UUID predmetId
    );
}
