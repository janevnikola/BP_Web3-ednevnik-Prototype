package com.nikola.web3ednevnikbackend.repository.schedulesAndClassesRepositories;

import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.Cas;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.RasporedSodrzi_Cas;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RasporedSodrzi_CasRepository extends JpaRepository<RasporedSodrzi_Cas, UUID> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value ="INSERT INTO RasporedSodrzi_Cas (raspored_Id, cas_Id)  VALUES (:rasporedId, :casId)")
    void dodadiCasVoRaspored(@Param("rasporedId") UUID rasporedId, @Param("casId") UUID casId);


    @Query(nativeQuery = true, value = " SELECT c.id AS id,c.ime, c.reden_cas AS redenCas,c.predmet_Id,c.active, c.denVo_Nedelata AS denVoNedelata FROM Cas c JOIN RasporedSodrzi_Cas rsc ON c.id = rsc.cas_Id WHERE rsc.raspored_Id = :rasporedId")
    List<CasResponseDTO> najdiGiSiteCasoviZaDadenRasporedId(@Param("rasporedId") UUID rasporedId);


    @Modifying
    @Transactional
    @Query(nativeQuery = true, value ="DELETE FROM RasporedSodrzi_Cas WHERE raspored_Id = :rasporedId AND cas_Id = :casId")
    void izbrisiCasOdRaspored(@Param("rasporedId") UUID rasporedId, @Param("casId") UUID casId);

    List<RasporedSodrzi_Cas> cas(Cas cas);

    @Query(nativeQuery = true, value = "SELECT raspored_id, cas_Id FROM RasporedSodrzi_Cas WHERE raspored_id = :rasporedId AND cas_id = :casId")
    RasporedSodrzi_Cas findRasporedInClas(UUID rasporedId, UUID casId);
}
