package com.nikola.web3ednevnikbackend.model.attendance;

import com.nikola.web3ednevnikbackend.model.users.Ucenik;
import com.nikola.web3ednevnikbackend.model.enums.PrisustvoStatus;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.Cas;
import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "prisustvo")
@Data
public class Prisustvo {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private LocalDate datum;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 10)
    private PrisustvoStatus status;

    @Column(columnDefinition = "TEXT")
    private String zabeleska;

    @ManyToOne
    @JoinColumn(name = "evidentiranoOd_Id")
    private Nastavnik evidentiranoOd;

    @ManyToOne
    @JoinColumn(name = "seOdnesuvaNaUcenikot_Id")
    private Ucenik seOdnesuvaNaUcenikot;

    @ManyToOne
    @JoinColumn(name = "zaCasot_Id")
    private Cas zaCasot;
}
