package com.nikola.web3ednevnikbackend.model.users;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name="admin_user")
@Data
public class Admin_User {
    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID",updatable = false,nullable = false)
    private UUID id;
    @Column(name="e_posta",nullable = false, unique = true, length=100)
    private String e_posta;
    @Column(name="lozinka",nullable = false, length = 255)
    private String lozinka;
    @Column(name="ime",nullable = false,length=30)
    private String ime;
    @Column(name="prezime",nullable = false, length=30)
    private String prezime;
    @Column(name = "active", nullable = false)
    private Boolean active = true;

}
