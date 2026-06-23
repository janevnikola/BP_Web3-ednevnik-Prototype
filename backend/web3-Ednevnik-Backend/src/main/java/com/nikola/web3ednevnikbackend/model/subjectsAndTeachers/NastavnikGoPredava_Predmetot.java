package com.nikola.web3ednevnikbackend.model.subjectsAndTeachers;


import com.nikola.web3ednevnikbackend.model.users.Nastavnik;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "nastavnikgopredava_predmetot")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NastavnikGoPredava_Predmetot {

    @EmbeddedId
    private NastavnikGoPredavaPredmetotId id;

    @ManyToOne
    @MapsId("nastavnikId")
    @JoinColumn(name = "nastavnik_id", columnDefinition = "UUID")
    private Nastavnik nastavnik;

    @ManyToOne
    @MapsId("predmetId")
    @JoinColumn(name = "predmet_id", columnDefinition = "UUID")
    private Predmet predmet;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class NastavnikGoPredavaPredmetotId implements Serializable {
        @Column(name = "nastavnik_id")
        private UUID nastavnikId;

        @Column(name = "predmet_id")
        private UUID predmetId;
    }
}