package com.nikola.web3ednevnikbackend.model.subjectsAndTeachers;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.Klas;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "predmet")
@Data
public class Predmet {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, length = 30)
    private String ime;

    @Column(name = "fond_casovi", nullable = false)
    private Integer fondCasovi;



    @Column(name = "active", nullable = false)
    private Boolean active;
    @ManyToMany(mappedBy = "predmeti")
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Klas> klasovi = new HashSet<>();
}
