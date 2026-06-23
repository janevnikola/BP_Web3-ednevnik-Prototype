package com.nikola.web3ednevnikbackend.model.announcements;

import com.nikola.web3ednevnikbackend.model.enums.soopstenieZaPlakjanjeStatus;
import com.nikola.web3ednevnikbackend.model.users.Blagajnik;
import com.nikola.web3ednevnikbackend.model.users.Direktor_Admin;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "soopstenieza_plakjanje")
@Data
public class SoopstenieZa_Plakjanje {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String naslov;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String sodrzina;

    @Column(nullable = false, precision = 38, scale = 18)
    private BigDecimal iznos;

    @Column(nullable = false, length = 10)
    private String valuta;

    @Column(name = "rokZa_Plakjanje", nullable = false)
    private LocalDate rokZaPlakjanje;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private soopstenieZaPlakjanjeStatus status;

    @ManyToOne
    @JoinColumn(name = "obrabotenoOd_Id")
    private Direktor_Admin obrabotenoOd_Id;

    @ManyToOne
    @JoinColumn(name = "sozdadenoOdBlagajnik_Id ", nullable = false)
    private Blagajnik sozdadenoOdBlagajnik;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();
}