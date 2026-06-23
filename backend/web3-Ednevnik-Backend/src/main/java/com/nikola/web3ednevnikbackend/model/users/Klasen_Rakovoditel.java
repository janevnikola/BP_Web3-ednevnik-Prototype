package com.nikola.web3ednevnikbackend.model.users;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name="klasen_rakovoditel")
@Data
@NoArgsConstructor
public class Klasen_Rakovoditel {
    @Id
    private UUID id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id", columnDefinition = "UUID")
    private Nastavnik Nastavnik;
    @Column(name = "active", nullable = false)
    private Boolean active = true;
}
