package com.nikola.web3ednevnikbackend.model.schedulesAndClasses;

import com.nikola.web3ednevnikbackend.model.enums.TipRaspored;
import com.nikola.web3ednevnikbackend.model.users.Direktor_Admin;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "raspored")
@Data
public class Raspored {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, length = 30)
    private String naslov;

    @Enumerated(EnumType.STRING)
    @Column(name="tip",nullable = false, length = 10)
    private TipRaspored tipRaspored;

    @ManyToOne
    @JoinColumn(name = "izgotvenod_id")
    private Direktor_Admin izgotvenOd;

    @Column(name="active", nullable = false)
    private Boolean active;
}