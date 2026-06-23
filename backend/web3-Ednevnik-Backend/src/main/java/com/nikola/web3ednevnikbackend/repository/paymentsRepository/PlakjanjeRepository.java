package com.nikola.web3ednevnikbackend.repository.paymentsRepository;

import com.nikola.web3ednevnikbackend.dto.payments.PlakjanjeProjection;
import com.nikola.web3ednevnikbackend.dto.payments.PlakjanjeResponseDTO;
import com.nikola.web3ednevnikbackend.model.enums.StatusPlakjanje;
import com.nikola.web3ednevnikbackend.model.payments.Plakjanje;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Repository
public interface PlakjanjeRepository extends JpaRepository<Plakjanje, UUID> {

    @Query(value = """
            SELECT EXISTS (
                SELECT 1 FROM plakjanje
                WHERE platenoOdRoditel_Id = CAST(:roditelId AS UUID)
                AND soopstenie_za_plakjanje_id = CAST(:soopstenieId AS UUID)
            )
            """, nativeQuery = true)
    boolean existsByPlatenoOdRoditelIdAndSoopstenieZaPlakjanjeId(@Param("roditelId") UUID roditelId,
                                                                 @Param("soopstenieId") UUID soopstenieId);

    @Query(value = """
            SELECT p.id, p.status, p.tx_hash, p.iznos, p.valuta, p.plateno_Na, p.platenoOdRoditel_id, p.soopstenie_za_plakjanje_id, p.created_at, k.ime, k.prezime FROM plakjanje p JOIN Korisnik k ON k.id = p.platenoOdRoditel_id WHERE p.platenoOdRoditel_id =  CAST(:roditelId AS UUID)
            """, nativeQuery = true)
    List<Object[]> findAllByRoditelId(@Param("roditelId") UUID roditelId);

    @Query(value = """
            SELECT p.id, p.status, p.tx_hash, p.iznos, p.valuta, p.plateno_Na, p.platenoOdRoditel_id, p.soopstenie_za_plakjanje_id, p.created_at, k.ime, k.prezime
            FROM plakjanje p
            JOIN Korisnik k ON k.id = p.platenoOdRoditel_id                                                          
            WHERE p.soopstenie_za_plakjanje_id = CAST(:soopstenieId AS UUID)
            """, nativeQuery = true)
    List<Object[]> findAllBySoopstenieId(@Param("soopstenieId") UUID soopstenieId);


    @Transactional
    @Query(nativeQuery = true, value = """
                INSERT INTO Plakjanje( status, tx_hash, valuta, plateno_Na, iznos, platenoOdRoditel_Id, soopstenie_za_plakjanje_id, created_at)
                    VALUES(CAST(:status AS payment_status), :tx_hash, :valuta, :plateno_Na, :iznos, :platenoOdRoditel_Id, :soopstenie_za_plakjanje_id, :created_at)
                    RETURNING id;
            
            """)
    UUID createPaymentInDB(@Param("status") String status,
                           @Param("tx_hash") String tx_hash,
                           @Param("valuta") String valuta,
                           @Param("plateno_Na") LocalDateTime plateno_Na,
                           @Param("iznos") BigDecimal iznos,
                           @Param("platenoOdRoditel_Id") UUID platenoOdRoditel_Id,
                           @Param("soopstenie_za_plakjanje_id") UUID soopstenie_za_plakjanje_id,
                           @Param("created_at") LocalDateTime created_at);

    @Query(nativeQuery = true, value = """
                    UPDATE Plakjanje
                    SET tx_hash = :tx_hash,
                        status  = CAST(:status AS payment_status),
                        plateno_Na = :plateno_Na
                    WHERE id = :id
            
            """)
    @Modifying
    @Transactional
    void updatePlakjanjeWithTxHashStatusAndPlatenoNa(@Param("id") UUID paymentId, @Param("tx_hash") String txHash, @Param("status") String plateno, @Param("plateno_Na") LocalDateTime now);

    @Query(nativeQuery = true, value = """
                    UPDATE Plakjanje
                      SET status  = CAST(:status AS payment_status),
                        plateno_Na = :plateno_Na
                    WHERE id = :id
            
            """)
    @Modifying
    @Transactional
    void updatePlakjanjeWithStatusAndPlatenoNa(@Param("id") UUID paymentId, @Param("status") String status, @Param("plateno_Na") LocalDateTime now);


    @Query(nativeQuery = true, value = """
                    UPDATE Plakjanje
                   SET status  = CAST(:status AS payment_status)
                    WHERE id = :id
            """)
    @Modifying
    @Transactional
    void updatePlakjanjeStatus(@Param("id") UUID id, @Param("status") String statusPlakjanje);


    @Query(nativeQuery = true, value = """
            SELECT p.id, p.status, p.tx_hash, p.iznos, p.valuta, p.plateno_na, p.platenoOdRoditel_id, p.soopstenie_za_plakjanje_id, p.created_at, k.ime, k.prezime
            FROM Plakjanje p
            join Korisnik k on k.id = p.platenoOdRoditel_id 
            WHERE p.id = :id
            """)
    Object[] findPlakjanjeById(@Param("id") UUID paymentId);


    @Query(nativeQuery = true, value = """
            SELECT id, status, tx_hash 
            FROM Plakjanje
            WHERE id = :id
            """)
    PlakjanjeProjection findPlakjanjeWithTxAndStatus(UUID id);


    @Query(nativeQuery = true, value = """
                SELECT id, status, iznos, valuta
                FROM Plakjanje
                WHERE id = :id
            """)
    Object[] findCreatedPlakjanjeById(@Param("id") UUID paymentId);
}
