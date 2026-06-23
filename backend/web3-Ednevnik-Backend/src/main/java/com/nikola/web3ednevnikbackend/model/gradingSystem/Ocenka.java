package com.nikola.web3ednevnikbackend.model.gradingSystem;

import com.nikola.web3ednevnikbackend.model.users.Ucenik;
import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.Predmet;
import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities.AktivnostZa_NedelenPlan;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "ocenka")
@Data
public class Ocenka {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private Integer ocenka;

    @Column(nullable = false)
    private LocalDate datum;

    @Column(columnDefinition = "TEXT")
    private String zabeleska;


    @ManyToOne
    @JoinColumn(name = "vnesena_Od")
    private Nastavnik vnesenaOd;


    @ManyToOne
    @JoinColumn(name = "dobienaZaUcenikot_Id")
    private Ucenik dobienaZaUcenikot;


    @ManyToOne
    @JoinColumn(name = "eZaPredmetot_Id")
    private Predmet eZaPredmetot;


    @ManyToOne
    @JoinColumn(name = "zaAktivnosta_id")
    private AktivnostZa_NedelenPlan zaAktivnosta;
}
