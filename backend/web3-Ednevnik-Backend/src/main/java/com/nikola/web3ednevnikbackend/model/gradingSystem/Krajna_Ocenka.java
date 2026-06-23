package com.nikola.web3ednevnikbackend.model.gradingSystem;

import com.nikola.web3ednevnikbackend.model.enums.VidKrajnaOcenka;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "krajna_ocenka")
@Data
@NoArgsConstructor
public class Krajna_Ocenka {

    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private VidKrajnaOcenka tip;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id", columnDefinition = "UUID")
    private Ocenka ocenka;
}