package com.nikola.web3ednevnikbackend.model.users;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name="nastavnik")
@Data
@NoArgsConstructor
public class Nastavnik {
    @Id
    private UUID id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id", columnDefinition = "UUID")
    private Korisnik korisnik;
    @Column(name = "active", nullable = false)
    private Boolean active = true;
}
