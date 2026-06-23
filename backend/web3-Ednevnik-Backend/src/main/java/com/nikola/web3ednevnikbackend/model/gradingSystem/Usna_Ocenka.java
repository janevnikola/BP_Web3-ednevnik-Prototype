package com.nikola.web3ednevnikbackend.model.gradingSystem;

import com.nikola.web3ednevnikbackend.model.enums.VidUsnoIsprasuvanje;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "usna_ocenka")
@Data
@NoArgsConstructor
public class Usna_Ocenka {

    @Id
    private UUID id;

    @Column(nullable = false, length = 50)
    private String tema;

    @Column(name = "osvoeni_poeni", nullable = false)
    private Integer osvoeniPoeni;

    @Column(name = "max_poeni", nullable = false)
    private Integer maxPoeni;

    @Enumerated(EnumType.STRING)
    @Column(name = "vid_isprasuvanje", nullable = false, length = 20)
    private VidUsnoIsprasuvanje vidIsprasuvanje;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id", columnDefinition = "UUID")
    private Ocenka ocenka;
}