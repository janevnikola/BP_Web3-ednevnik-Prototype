package com.nikola.web3ednevnikbackend.repository.subjectsAndTeachersRepository;


import com.nikola.web3ednevnikbackend.dto.subjects.NastavnikGoPredavaPredmetotResponseDTO;
import com.nikola.web3ednevnikbackend.dto.subjects.PredmetResponseDTO;
import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.NastavnikGoPredava_Predmetot;
import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.Predmet;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface PredmetRepository extends JpaRepository<Predmet, UUID> {


    @Query(nativeQuery = true, value = "SELECT id, ime, fond_casovi, active FROM Predmet")
    List<PredmetResponseDTO> findAllPredmeti();


    @Query(nativeQuery = true, value = "SELECT id, ime, fond_casovi, active FROM Predmet WHERE id = :id")
    PredmetResponseDTO findPredmetById(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Predmet(ime, fond_casovi, active) VALUES(:ime, :fond_casovi, :active)")
    void createPredmet(@Param("ime") String ime,
                       @Param("fond_casovi") Integer fond_casovi,

                        @Param("active") Boolean active);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Predmet(ime, fond_casovi, active) VALUES(:ime, :fond_casovi, :active)")
    void createOnlyPredmetInfo(@Param("ime") String ime,
                       @Param("fond_casovi") Integer fond_casovi,
                       @Param("active") Boolean active);



    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE Predmet SET active = false WHERE id = :id")
    void deletePredmetByIdButKeepHisRecords(@Param("id") UUID id);



    @Query(nativeQuery = true, value ="SELECT id, ime, fond_casovi, active FROM Predmet WHERE ime =:ime AND fond_casovi = :fond_casovi")
    PredmetResponseDTO findPredmetByNameAndFondCasovi( @Param("ime") String ime,  @Param("fond_casovi") Integer fond_casovi);


    @Modifying
    @Transactional
    @Query(value = "INSERT INTO NastavnikGoPredava_Predmetot (nastavnik_id, predmet_id) VALUES (:nastavnikId, :predmetId)", nativeQuery = true)
    void assignNastavnik(@Param("predmetId") UUID predmetId, @Param("nastavnikId") UUID nastavnikId);

    @Query(nativeQuery = true, value = "  SELECT \n" +
            "        ngp.nastavnik_id AS nastavnikId,\n" +
            "        k.ime AS ime,\n" +
            "        k.prezime AS prezime,\n" +
            "        ngp.predmet_id AS predmetId,\n" +
            "        p.ime AS predmetIme,\n" +
            "p.fond_casovi "+
            "    FROM nastavnikgopredava_predmetot ngp\n" +
            "    JOIN nastavnik n ON n.id = ngp.nastavnik_id\n" +
            "    JOIN korisnik k ON k.id = n.id\n" +
            "    JOIN predmet p ON p.id = ngp.predmet_id")
    List<NastavnikGoPredavaPredmetotResponseDTO> getAllTeachersSubjects();

    @Query(nativeQuery = true, value="  SELECT p.id, p.ime, p.fond_casovi, p.active FROM Predmet p INNER JOIN klasslusa_predmet ksp ON ksp.predmet_Id = p.id  WHERE ksp.klas_Id = :classId")
    List<PredmetResponseDTO> findAllPredmetiZaKlas(@Param("classId") UUID classId);
}