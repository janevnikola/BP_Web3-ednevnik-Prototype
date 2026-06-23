package com.nikola.web3ednevnikbackend.repository.schedulesAndClassesRepositories;

import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.Cas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CasRepository extends JpaRepository<Cas, UUID> {

    @Query(nativeQuery = true, value = "SELECT c.id, c.ime, c.reden_cas,c.predmet_Id, c.active, c.denVo_Nedelata FROM Cas c")
    List<CasResponseDTO> findAllCasovi();


    @Query(nativeQuery = true, value = "SELECT c.id, c.ime, c.reden_cas,c.predmet_Id,c.active, c.denVo_Nedelata FROM Cas c WHERE id = :id")
    CasResponseDTO findCasById(@Param("id") UUID id);

    @Query(nativeQuery = true, value="INSERT INTO (ime, reden_cas,predmet_Id, active,denVo_Nedelata ) VALUES(:ime,:reden_cas,:predmet_Id,:active :denVo_Nedelata)")
    void createCas(
            @Param("ime") String ime,
                   @Param("reden_cas") Integer reden_cas,
                   @Param("predmet_Id") UUID predmet_Id,
                   @Param("denVo_Nedelata") String denVo_Nedelata,
                   @Param("active") Boolean active
                   );
    @Query(nativeQuery = true, value = "UPDATE Cas SET active = false WHERE id = :id")
    void deleteCasByIdButKeepHisRecord(@Param("id") UUID id);

    @Query(nativeQuery = true, value="INSERT INTO CAS (ime, reden_cas,predmet_Id, active, denVo_Nedelata) VALUES(:ime, :reden_cas, :predmet_Id, :active, :denVo_Nedelata) RETURNING id")
    UUID createCasAndReturnId(
            @Param("ime") String ime,
            @Param("reden_cas") Integer reden_cas,
            @Param("predmet_Id") UUID predmet_Id,
            @Param("active") Boolean active,
            @Param("denVo_Nedelata") String denVo_Nedelata

    );

}
