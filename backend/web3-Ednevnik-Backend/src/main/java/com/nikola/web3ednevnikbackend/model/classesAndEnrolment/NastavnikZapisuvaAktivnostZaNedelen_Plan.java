package com.nikola.web3ednevnikbackend.model.classesAndEnrolment;


import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities.AktivnostZa_NedelenPlan;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "nastavnikzapisuvaaktivnostzanedelen_plan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NastavnikZapisuvaAktivnostZaNedelen_Plan {

    @EmbeddedId
    private NastavnikZapisuvaAktivnostZaNedelenPlan_Id id;

    @ManyToOne
    @MapsId("nastavnik_Id")
    @JoinColumn(name = "nastavnik_Id", columnDefinition = "UUID")
    private Nastavnik klasenRakovoditel;

    @ManyToOne
    @MapsId("aktivnostId")
    @JoinColumn(name = "aktivnostZaNedelenPlan_Id", columnDefinition = "UUID")
    private AktivnostZa_NedelenPlan aktivnost;


    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class NastavnikZapisuvaAktivnostZaNedelenPlan_Id implements Serializable {

        @Column(name = "nastavnik_Id")
        private UUID nastavnik_Id;

        @Column(name = "aktivnostZaNedelenPlan_Id")
        private UUID aktivnostId;
    }
}