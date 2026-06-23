package com.nikola.web3ednevnikbackend.model.subjectsAndTeachers;


import com.nikola.web3ednevnikbackend.model.classesAndEnrolment.Klas;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "klasslusa_predmet")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KlasSlusa_Predmet {

    @EmbeddedId
    private KlasSlusaPredmetId id;

    @ManyToOne
    @MapsId("klasId")
    @JoinColumn(name = "klas_id", columnDefinition = "UUID")
    private Klas klas;

    @ManyToOne
    @MapsId("predmetId")
    @JoinColumn(name = "predmet_id", columnDefinition = "UUID")
    private Predmet predmet;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class KlasSlusaPredmetId implements Serializable {
        @Column(name = "klas_id")
        private UUID klasId;

        @Column(name = "predmet_id")
        private UUID predmetId;
    }
}
