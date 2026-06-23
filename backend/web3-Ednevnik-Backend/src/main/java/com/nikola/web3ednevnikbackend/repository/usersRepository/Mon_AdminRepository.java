package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.MonAdminResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Mon_Admin;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface Mon_AdminRepository extends JpaRepository<Mon_Admin, UUID> {

    @Query(nativeQuery = true, value = "SELECT ma.id, au.e_posta, au.ime, au.prezime,  ma.active FROM Mon_Admin ma JOIN Admin_User au ON ma.id = au.id WHERE au.active = true AND ma.active = true")
    List<MonAdminResponseDTO> findAllMon_Admins();


    @Query(nativeQuery = true, value = "SELECT ma.id, au.e_posta, au.ime, au.prezime,ma.active FROM Mon_Admin ma JOIN Admin_User au ON ma.id = au.id WHERE ma.id = :id")
    MonAdminResponseDTO findMonAdminBy_Id(@Param("id") UUID id);


    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Mon_Admin (id, active) VALUES (:id, :active)", nativeQuery = true)
    void createMon_Admin(@Param("id") UUID id,
                         @Param("active") Boolean active
                         );
}
