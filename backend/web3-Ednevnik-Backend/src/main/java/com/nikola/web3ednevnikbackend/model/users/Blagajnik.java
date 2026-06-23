package com.nikola.web3ednevnikbackend.model.users;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name="blagajnik")
@Data
public class Blagajnik {
    @Id
    private UUID id;
    @Column(name="metamusk_adresa", nullable=false, length = 80)
    private String metamusk_adresa;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id", columnDefinition = "UUID")
    private Korisnik korisnik;
    @Column(name = "active", nullable = false)
    private Boolean active = true;
}
