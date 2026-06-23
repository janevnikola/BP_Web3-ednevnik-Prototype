package com.nikola.web3ednevnikbackend.repository.attendanceRepository;

import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoDetalDTO;
import com.nikola.web3ednevnikbackend.dto.attendance.PrisustvoResponseDTO;
import com.nikola.web3ednevnikbackend.model.attendance.Prisustvo;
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
public interface PrisustvoRepository extends JpaRepository<Prisustvo, UUID> {


    @Query(nativeQuery = true, value = "SELECT p.id, p.datum, p.status, p.zabeleska, p.evidentiranoOd_Id, p.seOdnesuvaNaUcenikot_Id, p.zaCasot_Id FROM Prisustvo p")
    List<PrisustvoResponseDTO> findAllPrisustva();

    @Query(nativeQuery = true, value = "SELECT p.id, p.datum, p.status, p.zabeleska, p.evidentiranoOd_Id, p.seOdnesuvaNaUcenikot_Id, p.zaCasot_Id FROM Prisustvo p WHERE p.id =:id")
    PrisustvoResponseDTO findPrisustvoById(@Param("id") UUID id);


    @Query(nativeQuery = true, value = "SELECT p.id, p.datum, p.status, p.zabeleska, p.evidentiranoOd_Id, p.seOdnesuvaNaUcenikot_Id, p.zaCasot_Id FROM Prisustvo p WHERE datum = :datum AND status = :status AND  zabeleska = :zabeleska AND evidentiranoOd_Id = :evidentiranoOd_Id AND seOdnesuvaNaUcenikot_Id = :seOdnesuvaNaUcenikot_Id AND zaCasot_Id = :zaCasot_Id")
    UUID findPrisustvoByParams(@Param("datum") LocalDate datum,
                               @Param("status") String status,
                               @Param("zabeleska") String zabeleska,
                               @Param("evidentiranoOd_Id") UUID evidentiranoOd_Id,
                               @Param("seOdnesuvaNaUcenikot_Id") UUID seOdnesuvaNaUcenikot_Id,
                               @Param("zaCasot_Id")  UUID zaCasot_Id
                               );

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value ="INSERT INTO Prisustvo (datum, status, zabeleska, evidentiranoOd_Id, seOdnesuvaNaUcenikot_Id, zaCasot_Id) VALUES (:datum, :status, :zabeleska, :nastavnikId, :ucenikId, :casId)")
    void createPrisustvo(@Param("datum") LocalDate datum,
                          @Param("status") String status,
                          @Param("zabeleska") String zabeleska,
                          @Param("nastavnikId") UUID nastavnikId,
                          @Param("ucenikId") UUID ucenikId,
                          @Param("casId") UUID casId);


    //najdi gi site zapisi za prisustva za odreden ucenik
    @Query(nativeQuery = true, value = "SELECT   p.id, p.datum, p.status, p.zabeleska, p.evidentiranoOd_id, p.seOdnesuvaNaUcenikot_id, p.zaCasot_id FROM Prisustvo p WHERE seOdnesuvaNaUcenikot_Id = :ucenikId ORDER BY p.datum DESC")
    List<PrisustvoDetalDTO> findAllPrisustvaByUcenikId(@Param("ucenikId") UUID ucenikId);



    //najdi gi site prisustva za eden cas
    @Query(nativeQuery = true, value = "SELECT * FROM Prisustvo WHERE zaCasot_Id = :casId")
    List<Prisustvo> findAllPrisustvaByCasId(@Param("casId") UUID casId);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM Prisustvo WHERE id = :id")
    void deletePrisustvoById(@Param("id") UUID id);


    @Query(nativeQuery = true, value = """
            
            SELECT 
               p.id AS p_id,
                p.datum,
                p.status,
                p.zabeleska,
                  k.id AS n_id,
                  k.e_posta,
                  k.ime,
                  k.prezime,
                  k.pol,
                  k.adresa,
                  k.kreiranod_id,
                  k.active,
            
                  c.id AS c_id,
                  c.ime,
                  c.reden_cas,
                  c.predmet_id,
                  c.active,
                  c.denvo_nedelata
            
              FROM prisustvo p
              JOIN nastavnik n ON p.evidentiranoOd_Id = n.id
              JOIN korisnik k ON n.id = k.id  
              JOIN cas c ON p.zaCasot_Id = c.id
              WHERE p.seOdnesuvaNaUcenikot_Id =:ucenikId""")
    List<Object[]> findDetailedNative(UUID ucenikId);
}
