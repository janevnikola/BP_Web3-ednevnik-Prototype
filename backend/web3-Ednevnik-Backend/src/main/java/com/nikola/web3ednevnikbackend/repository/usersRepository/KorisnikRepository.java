package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.KorisnikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.KorisnikSecurityDTO;
import com.nikola.web3ednevnikbackend.model.users.Korisnik;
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
public interface KorisnikRepository extends JpaRepository<Korisnik, UUID> {

    @Query(nativeQuery = true, value="SELECT k.e_posta, k.lozinka, k.ime, k.prezime, k.pol, k.adresa, k.kreiranOd_id, k.active FROM Korisnik k WHERE k.active = true")
    List<KorisnikResponseDTO> findAllKorisnici();

    @Query(nativeQuery = true, value = "SELECT k.id, k.e_posta, k.ime, k.prezime, k.pol, k.adresa, k.kreiranOd_id, k.active FROM Korisnik k WHERE id = :id")
    KorisnikResponseDTO findKorisnikById(@Param("id") UUID id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Korisnik(e_posta,lozinka,ime,prezime,pol,adresa,kreiranOd_id, active)VALUES(:e_posta,:lozinka,:ime,:prezime,:pol,:adresa,:kreiranOd_id, :active) RETURNING id")
    UUID createKorisnikAndGetId(@Param("e_posta") String e_posta,
                        @Param("lozinka") String lozinka,
                        @Param("ime") String ime,
                        @Param("prezime") String prezime,
                        @Param("pol") String pol,
                        @Param("adresa") String adresa,
                        @Param("kreiranOd_id") UUID kreiranOd_id,
                                @Param("active") Boolean active
                        );
    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO Korisnik(e_posta,lozinka,ime,prezime,pol,adresa,kreiranOd_id, active) VALUES(:e_posta,:lozinka,:ime,:prezime,:pol,:adresa,:kreiranOd_id, :active)")
    void createKorisnik(@Param("e_posta") String e_posta,
                                @Param("lozinka") String lozinka,
                                @Param("ime") String ime,
                                @Param("prezime") String prezime,
                                @Param("pol") String pol,
                                @Param("adresa") String adresa,
                                @Param("kreiranOd_id") UUID kreiranOd_id,
                        @Param("active") Boolean active
    );
    @Query(value = "SELECT id FROM Korisnik WHERE e_posta = :email", nativeQuery = true)
    UUID findKorisnikIdByEmail(@Param("email") String email);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value="UPDATE Korisnik SET active = false WHERE id = :id")
    void deleteKorisnikByIdButKeepTheRecord(@Param("id") UUID id);

    @Query(nativeQuery = true, value = "SELECT au.id, au.e_posta, au.lozinka, au.ime, au.prezime, au.active FROM Korisnik au WHERE e_posta = :email")
    Optional<KorisnikSecurityDTO> getKorisnikSecurityByEmail(@Param("email") String ePosta);

    @Modifying
    @Transactional
    @Query(value = "UPDATE Korisnik SET active = :newStatus WHERE id = :korisnikId", nativeQuery = true)
    void updateActiveStatus(@Param("korisnikId") UUID id, @Param("newStatus") boolean newStatus);

    @Query(value = "SELECT active FROM Korisnik WHERE id = :korisnikId", nativeQuery = true)
    Boolean findActiveStatus(@Param("korisnikId") UUID id);

}
