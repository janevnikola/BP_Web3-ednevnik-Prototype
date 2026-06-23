package com.nikola.web3ednevnikbackend.repository.usersRepository;

import com.nikola.web3ednevnikbackend.dto.users.AdminSecurityDTO;
import com.nikola.web3ednevnikbackend.dto.users.AdminUserResponseDTO;
import com.nikola.web3ednevnikbackend.model.users.Admin_User;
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
public interface AdminUserRepository extends JpaRepository<Admin_User, UUID> {

    @Query(nativeQuery = true, value = "SELECT au.id, au.e_posta, au.ime, au.prezime, au.active FROM Admin_User au WHERE au.active = true")
    List<AdminUserResponseDTO> findAllAdminUsers();

    @Query(nativeQuery = true, value="SELECT au.id, au.e_posta, au.ime, au.prezime,au.active FROM Admin_User au WHERE au.id =:id")
    Optional<AdminUserResponseDTO> findAdminUserBy_Id(@Param("id") UUID id);

    @Query(nativeQuery = true,value = "SELECT au.id, au.e_posta, au.ime, au.prezime, au.active FROM admin_user au WHERE e_posta = :email")
    AdminUserResponseDTO findAdminUserIdByEmail(@Param("email") String email);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value="INSERT INTO Admin_User(e_posta, lozinka, ime, prezime, active) VALUES(:e_posta, :lozinka, :ime, :prezime, :active)")
    void createAdmin_User(@Param("e_posta") String e_posta,
                          @Param("lozinka") String lozinka,
                          @Param("ime") String ime,
                          @Param("prezime") String prezime,
                          @Param("active") Boolean active
                          );

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO Admin_User (e_posta, lozinka, ime, prezime, active) VALUES (:email, :pw, :name, :surname, :active) RETURNING id", nativeQuery = true)
     UUID createAdmin_UserAndGetId(@Param("e_posta") String e_posta,
                          @Param("lozinka") String lozinka,
                          @Param("ime") String ime,
                          @Param("prezime") String prezime,
                                   @Param("active") Boolean active
    );

    @Modifying
    @Transactional
    @Query(value = " UPDATE admin_user SET active = false WHERE id = :id", nativeQuery = true)
    void deactivateAdminUser(@Param("id") UUID id);

    @Query(nativeQuery = true, value="SELECT au.id, au.e_posta, au.lozinka, au.ime, au.prezime, au.active FROM admin_user au WHERE e_posta = :email")
    Optional<AdminSecurityDTO> findAdminSecurityDTOByEmail(@Param("email") String email);
}
