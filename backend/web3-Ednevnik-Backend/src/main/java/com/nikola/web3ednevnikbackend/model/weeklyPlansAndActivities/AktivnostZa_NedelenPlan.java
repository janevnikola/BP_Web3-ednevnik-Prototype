package com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities;

import com.nikola.web3ednevnikbackend.model.subjectsAndTeachers.Predmet;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "aktivnostza_nedelenplan")
@Data
public class AktivnostZa_NedelenPlan {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;


    @Column(name = "naslov", nullable = false, length = 30)
    private String naslov;

    @Column(name = "opis", length = 80, nullable = false)
    private String opis;

    @Column(name="active", nullable = false)
    private Boolean active;
    @Column(name ="denVo_Nedelata", nullable = false, length = 10)
    private String denVo_Nedelata;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "predmet_id", nullable = false)
    private Predmet predmet;

}
