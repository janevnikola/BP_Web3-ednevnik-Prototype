package com.nikola.web3ednevnikbackend.model.users;


import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.Klas;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name="ucenik")
@Data
public class Ucenik {

    @Id
    private UUID id;

    @Column(name = "mestoNa_ragjanje", nullable = false, length = 30)
    private String mestoNaRagjanje;

    @Column(name = "mobilen_telefon", nullable = false, length = 15)
    private String mobilenTelefon;

    @Column(name = "datumNa_ragjanje", nullable = false)
    private LocalDate datumNaRagjanje;

    @ManyToOne
    @JoinColumn(name = "staratel_id")
    private Roditel staratel;

    @ManyToOne
    @JoinColumn(name = "uciVoKlas_id")
    private Klas uciVoKlas;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id", columnDefinition = "UUID")
    private Korisnik korisnik;
    @Column(name = "active", nullable = false)
    private Boolean active = true;
}

