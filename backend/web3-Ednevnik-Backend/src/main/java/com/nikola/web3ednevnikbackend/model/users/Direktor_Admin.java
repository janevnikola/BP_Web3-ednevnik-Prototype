package com.nikola.web3ednevnikbackend.model.users;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name="direktor_admin")
@Data
public class Direktor_Admin {

    @Id
    private UUID id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id", columnDefinition = "UUID")
    private Admin_User adminUser;

    @ManyToOne
    @JoinColumn(name="kreiran_od", referencedColumnName = "id")
    private Mon_Admin kreiranOd;
    @Column(name = "active", nullable = false)
    private Boolean active = true;
}
