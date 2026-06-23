package com.nikola.web3ednevnikbackend.repository.annoucements;


import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieResponseDTO;
import com.nikola.web3ednevnikbackend.model.announcements.Soopstenie;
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
public interface SoopstenieRepository extends JpaRepository<Soopstenie, UUID> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Soopstenie (naslov, sodrzina, kreirano_Na, zaKlas_Id, postiranoOd_Id, active) VALUES (:naslov, :sodrzina, :kreiranoNa, :zaKlas_Id, :postiranoOd_Id, :active)")
    void createSoopstenie(@Param("naslov") String naslov,
                          @Param("sodrzina") String sodrzina,
                          @Param("kreiranoNa") LocalDate kreiranoNa,
                          @Param("zaKlas_Id") UUID zaKlas_Id,
                          @Param("postiranoOd_Id") UUID postiranoOd_Id,
                          @Param("active") Boolean active);


    @Query(nativeQuery = true, value ="SELECT * FROM Soopstenie  WHERE zaKlas_Id = :klasId ORDER BY kreirano_Na DESC")
    List<SoopstenieResponseDTO> findAllSoopstenijaZaKlasId(@Param("klasId") UUID klasId);



    @Query(nativeQuery = true, value = "SELECT id, naslov, sodrzina, kreirano_Na, zaKlas_Id, postiranoOd_Id, active FROM Soopstenie")
    List<SoopstenieResponseDTO> findAllSoopstenija();

    @Query(nativeQuery = true, value = "SELECT id, naslov, sodrzina, kreirano_Na, zaKlas_Id, postiranoOd_Id, active FROM Soopstenie WHERE id = :id")
    SoopstenieResponseDTO findSoopstenieById(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE Soopstenie SET active = false WHERE id = :id")
    void deleteSoopstenieByIdButKeepHisRecords(@Param("id") UUID id);

    @Query(nativeQuery = true, value = "SELECT id, naslov, sodrzina, kreirano_Na, zaKlas_Id, postiranoOd_Id, active FROM Soopstenie WHERE naslov = :naslov AND kreirano_Na = :kreirano_Na AND zaKlas_Id = :zaKlas_Id AND postiranoOd_Id = :postiranoOd_Id")

    SoopstenieResponseDTO findSoopstenieByParams(String naslov, LocalDate kreirano_Na, UUID zaKlas_Id,UUID postiranoOd_Id);

    @Query(nativeQuery = true, value=" SELECT s.id, s.naslov, s.sodrzina, s.kreirano_na, s.zaKlas_id, s.postiranoOd_id, s.active FROM soopstenie s WHERE s.zaKlas_id = :classId AND s.active = true ORDER BY s.kreirano_na DESC")
    List<SoopstenieResponseDTO> findAllByKlasId(UUID classId);
}

