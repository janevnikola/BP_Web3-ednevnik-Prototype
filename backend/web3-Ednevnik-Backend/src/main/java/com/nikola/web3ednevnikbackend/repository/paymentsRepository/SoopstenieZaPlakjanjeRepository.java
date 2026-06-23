package com.nikola.web3ednevnikbackend.repository.paymentsRepository;

import com.nikola.web3ednevnikbackend.dto.payments.SoopstenieZaPlakjanjeResponseDTO_direktorAdmin;
import com.nikola.web3ednevnikbackend.dto.payments.SoopstenieZaPlakjanjeResponseDTO_roditel;
import com.nikola.web3ednevnikbackend.model.announcements.SoopstenieZa_Plakjanje;
import com.nikola.web3ednevnikbackend.model.enums.soopstenieZaPlakjanjeStatus;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface SoopstenieZaPlakjanjeRepository extends JpaRepository<SoopstenieZa_Plakjanje, UUID> {


    @Query(nativeQuery = true, value = """
            
               SELECT
                      s.id,
                      s.naslov,
                      s.sodrzina,
                      s.iznos,
                      s.valuta,
                      s.rokZa_Plakjanje,
                      s.status,
                      s.created_at,
                      b.ime AS blagajnik_ime,
                      b.prezime AS blagajnik_prezime,
                      CASE
                          WHEN EXISTS (
                              SELECT 1
                              FROM Plakjanje p
                              WHERE p.soopstenie_za_plakjanje_id = s.id
                              AND p.platenoOdRoditel_Id = :roditelId
                              AND p.status != 'KREIRANO'
                          ) THEN TRUE
                          ELSE FALSE
                      END AS has_paid
                  FROM SoopstenieZa_Plakjanje s
                      JOIN blagajnik b
                      ON b.id = s.sozdadenoOdBlagajnik_id
                  WHERE s.active = TRUE
                      AND s.status = 'APPROVED'
                      AND s.rokZa_Plakjanje >= CURRENT_DATE
                  ORDER BY s.created_at DESC
            """)
    List<Object[]> getAllActiveSoopstenijaZaPlakjanje_Roditel_VIEW(@Param("roditelId") UUID roditelId);

    @Query(nativeQuery = true, value = """
                      SELECT
                            s.id,
                            s.naslov,
                            s.sodrzina,
                            s.iznos,
                            s.valuta,
                            s.rokZa_plakjanje,
                            s.status,
                            s.active,
                            s.created_at,
                            s.sozdadenoOdBlagajnik_id,
                            s.obrabotenoOd_Id
            
                        FROM soopstenieza_plakjanje s
                        WHERE s.sozdadenoOdBlagajnik_id = :blagajnikId
                        ORDER BY s.created_at DESC
            
            """)
    List<Object[]> getAllActiveSoopstenijaZaPlakjanje_Blagajnik_VIEW(@Param("blagajnikId") UUID blagajnikId);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value =
            """
                    INSERT INTO SoopstenieZa_Plakjanje (naslov, sodrzina, iznos, valuta, rokZa_Plakjanje, status, sozdadenoOdBlagajnik_Id, active)
                    VALUES (:naslov, :sodrzina, :iznos, :valuta, :rokZaPlakjanje, CAST(:status AS notice_status), :sozdadenoOdBlagajnikId, :active)
                    """)
    void createSoopstenieZaPlakjanje(@Param("naslov") String naslov,
                                     @Param("sodrzina") String sodrzina,
                                     @Param("iznos") BigDecimal iznos,
                                     @Param("valuta") String valuta,
                                     @Param("rokZaPlakjanje") LocalDate rokZaPlakjanje,
                                     @Param("status") String status,
                                     @Param("sozdadenoOdBlagajnikId") UUID sozdadenoOdBlagajnikId,
                                     @Param("active") Boolean active
    );

    @Query(value = "SELECT EXISTS(SELECT 1 FROM SoopstenieZa_Plakjanje WHERE naslov = :naslov AND active = true)", nativeQuery = true)
    boolean existsByNaslov(@Param("naslov") String naslov);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value =
            """
                    
                  UPDATE SoopstenieZa_Plakjanje
                    SET obrabotenoOd_Id = :adminId,
                        status = CAST(:status AS notice_status)
                    WHERE id = :id
                    """
    )
    void odobriSoopstenieZaPlakjanje(@Param("id") UUID id, @Param("adminId") UUID adminId, @Param("status") String status);


    @Query(nativeQuery = true, value = "SELECT * FROM SoopstenieZa_Plakjanje WHERE obrabotenoOd_Id IS NULL")
    List<SoopstenieZa_Plakjanje> findPendingApprovals();

    @Query(nativeQuery = true, value = """
                SELECT s.id, s.naslov, s.sodrzina, s.iznos, s.valuta, s.rokZa_Plakjanje, s.status, s.created_at, k.ime, k.prezime
            FROM SoopstenieZa_Plakjanje s
            LEFT JOIN Blagajnik bl
            ON s.sozdadenoOdBlagajnik_Id = bl.id
            LEFT JOIN Korisnik k
            ON bl.id = k.id
            WHERE s.id = :soopstenieId
            """)
    Object [] findSoopstenieZa_PlakjanjeById_Roditel(@Param("soopstenieId") UUID soopstenieId);

    @Query(nativeQuery = true, value = """

            SELECT
                s.id,
                s.naslov,
                s.sodrzina,
                s.iznos,
                s.valuta,
                s.rokZa_Plakjanje,
                s.status,
                s.active,
                s.created_At,
                s.sozdadenoOdBlagajnik_Id,
                s.obrabotenoOd_Id,
                au.ime,
                au.prezime
            FROM SoopstenieZa_Plakjanje s
            LEFT JOIN Direktor_Admin da
                ON s.obrabotenoOd_Id = da.id
            LEFT JOIN Admin_User au
                ON da.id = au.id
            WHERE s.id = :soopstenieId               
                                        """)
    Object [] findSoopstenieZa_PlakjanjeById_DirektorAdmin(@Param("soopstenieId") UUID soopstenieId);


    @Query(nativeQuery = true, value = """
            SELECT s.id, s.naslov, s.sodrzina, s.iznos, s.valuta, s.rokZa_Plakjanje, s.status, s.active, s.created_At, 
                   s.sozdadenoOdBlagajnik_Id,s.obrabotenoOd_Id,au.ime, au.prezime 
            FROM SoopstenieZa_Plakjanje  s 
                              LEFT JOIN Direktor_Admin da
                            ON s.obrabotenoOd_Id = da.id
                        LEFT JOIN Admin_User au
                            ON da.id = au.id                                 
                        WHERE (:status is NULL OR s.status = CAST(:status AS notice_status))
            
            """)
    List<Object[]> getAllActiveSoopstenijaZaPlakjanje_DirektorAdmin_VIEW(@Param("status") String status);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value =
            """ 
                  UPDATE SoopstenieZa_Plakjanje
                    SET obrabotenoOd_Id = :adminId,
                        status = CAST(:status AS notice_status)
                    WHERE id = :id
                    """
    )
    void odbijSoopstenieZaPlakjanje(@Param("id") UUID soopstenieId, @Param("adminId") UUID direktorId, @Param("status") String status);



    @Query(nativeQuery = true, value = """
            
             SELECT s.id, s.naslov, s.sodrzina, s.iznos, s.valuta, s.rokZa_Plakjanje, s.status, s.created_at, k.ime, k.prezime
             FROM SoopstenieZa_Plakjanje s
             LEFT JOIN Blagajnik bl
             ON s.sozdadenoOdBlagajnik_Id = bl.id
             LEFT JOIN Korisnik k
             ON bl.id = k.id
            WHERE s.status = 'APPROVED'
            """
    )
    List<Object[]> getAllApprovedSoopstenija();
}
