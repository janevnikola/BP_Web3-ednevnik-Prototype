package com.nikola.web3ednevnikbackend.model.users;


import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "roditel")
@Data
public class Roditel {
    @Id
    private UUID id;

    @Column(name="metamusk_adresa", length = 80, nullable = false)
    private String metamusk_adresa;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id", columnDefinition = "UUID")
    private Korisnik korisnik;
    @Column(name = "active", nullable = false)
    private Boolean active = true;
}
