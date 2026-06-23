package com.nikola.web3ednevnikbackend.model.weeklyPlansAndActivities;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "nedelenplanopfakja_aktivnosti")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NedelenPlanOpfakja_Aktivnosti {

    @EmbeddedId
    private NedelenPlanOpfakjaAktivnostiId id;

    @ManyToOne
    @MapsId("nedelenPlanId")
    @JoinColumn(name = "nedelenPlan_Id", columnDefinition = "UUID")
    private Nedelen_Plan nedelenPlan;

    @ManyToOne
    @MapsId("aktivnostId")
    @JoinColumn(name = "aktivnostZaNedelenPlan_Id", columnDefinition = "UUID")
    private AktivnostZa_NedelenPlan aktivnost;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class NedelenPlanOpfakjaAktivnostiId implements Serializable {

        @Column(name = "nedelenPlan_Id")
        private UUID nedelenPlanId;

        @Column(name = "aktivnostZaNedelenPlan_Id")
        private UUID aktivnostId;
    }
}