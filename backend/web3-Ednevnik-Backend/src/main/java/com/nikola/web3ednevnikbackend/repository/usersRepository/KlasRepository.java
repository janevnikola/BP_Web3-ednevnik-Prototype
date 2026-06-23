package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.Klas;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface KlasRepository extends JpaRepository<Klas, UUID> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Klas(godinaNa_Slusanje, paralelka, oddelenie, active, klasen_rakovoditel_id) VALUES(:godinaNa_Slusanje, :paralelka, :oddelenie,:active, :klasen_rakovoditel_id)")
    void createKlas(@Param("godinaNa_Slusanje") String godinaNa_Slusanje,
                     @Param("paralelka") Character paralelka,
                     @Param("oddelenie") Integer oddelenie,
                     @Param("active") Boolean active,
                     @Param("klasen_rakovoditel_id") UUID klasen_rakovoditel_id
                     );

    @Query(nativeQuery = true, value="SELECT k.id, k.godinaNa_Slusanje, k.paralelka, k.oddelenie, k.koristirasporedId,k.active, k.klasen_rakovoditel_Id FROM Klas k WHERE k.active = true")
    List<KlasResponseDTO> findAllKlasovi();

    @Query(nativeQuery = true, value = " SELECT id FROM klas WHERE godinaNa_Slusanje = :godina AND paralelka = :paralelka AND oddelenie = :oddelenie AND klasen_rakovoditel_id = :klasenId ORDER BY id DESC LIMIT 1")
    UUID findKlasId(@Param("godina") String godina,
                    @Param("paralelka") Character paralelka,
                    @Param("oddelenie") Integer oddelenie,

                    @Param("klasenId") UUID klasenId);


    @Query(nativeQuery = true, value ="SELECT k.id, k.godinaNa_Slusanje, k.paralelka, k.oddelenie, k.koristiRasporedId, k.active, k.klasen_rakovoditel_Id FROM Klas k WHERE k.id = :id")
    KlasResponseDTO findKlasById(UUID id);

    @Modifying
    @Transactional
    @Query("UPDATE Klas SET active = false WHERE id = :id")
    void deleteKlasButKeepHisRecord(@Param("id") UUID id);


    @Modifying
    @Transactional
    @Query(value = "UPDATE Klas SET klasen_rakovoditel_id = :klasenRakovoditelId WHERE id = :classId", nativeQuery = true)
    void updateKlasenRakovoditel(@Param("klasenRakovoditelId") UUID klasenRakovoditelId,
                            @Param("classId") UUID classId);

    @Query(nativeQuery = true, value = "SELECT k.id, k.godinaNa_Slusanje, k.paralelka, k.oddelenie, k.koristiRasporedId, k.active, k.klasen_Rakovoditel_Id  FROM Klas k   WHERE k.klasen_rakovoditel_id = :teacherId")
    KlasResponseDTO findByKlasenRakovoditelId(@Param("teacherId") UUID teacherId);

    @Query(nativeQuery = true, value = "UPDATE Klas SET koristirasporedid = :rasporedId WHERE id = :klasid")
    @Transactional
    @Modifying
    void updateRasporedZaKlas(@Param("klasid") UUID klasId,@Param("rasporedId") UUID rasporedId);
}
