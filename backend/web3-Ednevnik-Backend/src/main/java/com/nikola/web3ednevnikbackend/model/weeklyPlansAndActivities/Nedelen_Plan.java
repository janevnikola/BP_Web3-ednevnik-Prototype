package com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities;


import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.Klas;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "nedelen_plan")
@Data
public class Nedelen_Plan {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "datum_Od", nullable = false)
    private LocalDate datumOd;

    @Column(name = "datum_Do", nullable = false)
    private LocalDate datumDo;

    @ManyToOne
    @JoinColumn(name = "sledenOdKlas_Id")
    private Klas sledenOdKlas;

    @Column(name = "active", nullable = false)
    private Boolean active;
}
