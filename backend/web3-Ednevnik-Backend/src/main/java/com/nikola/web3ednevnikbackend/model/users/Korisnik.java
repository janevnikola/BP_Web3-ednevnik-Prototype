package com.nikola.web3ednevnikbackend.model.users;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name="korisnik")
@Data
public class Korisnik {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(name="e_posta", nullable = false, unique = true, length = 100)
    private String e_posta;

    @Column(nullable = false, length = 255)
    private String lozinka;

    @Column(nullable = false, length = 30)
    private String ime;

    @Column(nullable = false, length = 30)
    private String prezime;

    @Column(nullable = false, length = 10)
    private String pol;

    @Column(length = 100)
    private String adresa;

    @ManyToOne
    @JoinColumn(name="kreiranod_id", referencedColumnName = "id")
    private Admin_User kreiranOd_id;
    @Column(name = "active", nullable = false)
    private Boolean active = true;
}
