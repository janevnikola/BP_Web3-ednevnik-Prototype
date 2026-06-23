package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.DirektorAdminResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Direktor_Admin;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface Direktor_AdminRepository extends JpaRepository<Direktor_Admin, UUID> {

    @Query(nativeQuery = true, value = "SELECT da.id AS id, au.e_posta AS e_posta, au.ime AS ime, au.prezime AS prezime, da.kreiran_od AS kreiranOdId, da.active FROM direktor_admin da JOIN admin_user au ON da.id = au.id WHERE au.active = true AND au.active = true")
    List<DirektorAdminResponseDTO> findAllDirektor_Admins();

    @Query(nativeQuery = true, value =
            "SELECT da.id AS id, au.e_posta AS e_posta, au.ime AS ime, au.prezime AS prezime, da.kreiran_od AS kreiranOdId, da.active FROM direktor_admin da JOIN admin_user au ON da.id = au.id WHERE da.id = :id")
    DirektorAdminResponseDTO findDirektor_AdminById(@Param("id") UUID id);


    @Modifying
    @Transactional
    @Query(nativeQuery = true,
            value = "INSERT INTO Direktor_Admin (id, kreiran_Od, active) VALUES (:directorId, :monAdminId, :active)")
    void createDirektor_Admin(UUID directorId,
                              UUID monAdminId,
                              @Param("active") Boolean active
    );

    @Modifying
    @Transactional
    @Query(value = "UPDATE Direktor_Admin SET active = false WHERE id = :id", nativeQuery = true)
    void deactivateDirektorAdminRole(@Param("id") UUID id);
}
