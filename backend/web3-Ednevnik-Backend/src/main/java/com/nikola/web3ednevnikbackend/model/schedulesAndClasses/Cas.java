package com.nikola.web3ednevnikbackend.model.schedulesAndClasses;


import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "cas")
@Data
public class Cas {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;
    @Column(name="ime", nullable = false)
    private String ime;

    @Column(name = "reden_cas", nullable = false)
    private Integer reden_cas;

    @Column(name = "predmet_Id", nullable = false)
    private UUID predmet_Id;

    @Column(name="active", nullable = false)
    private Boolean active;

    @Column(name = "denVo_Nedelata", nullable = false, length=10)
    private String denVo_Nedelata;

}
