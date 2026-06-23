package com.nikola.web3ednevnikbackend.model.announcements;

import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.Klas;
import com.nikola.web3ednevnikbackend.model.users.Klasen_Rakovoditel;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "soopstenie")
@Data
public class Soopstenie {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, length = 30)
    private String naslov;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String sodrzina;

    @Column(name = "kreirano_na", nullable = false)
    private LocalDate kreiranoNa;

    @ManyToOne
    @JoinColumn(name = "zaKlas_Id")
    private Klas zaKlas;

    @ManyToOne
    @JoinColumn(name = "postiranoOd_Id")
    private Klasen_Rakovoditel postiranoOd;

    @Column(name ="active", nullable = false)
    private Boolean active;

}
