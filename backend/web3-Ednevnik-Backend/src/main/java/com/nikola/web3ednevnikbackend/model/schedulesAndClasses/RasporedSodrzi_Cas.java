package com.nikola.web3ednevnikbackend.model.schedulesAndClasses;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "rasporedsodrzi_cas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RasporedSodrzi_Cas {

    @EmbeddedId
    private RasporedSodrziCasId id;

    @ManyToOne
    @MapsId("rasporedId")
    @JoinColumn(name = "raspored_Id", columnDefinition = "UUID")
    private Raspored raspored;

    @ManyToOne
    @MapsId("casId")
    @JoinColumn(name = "cas_Id", columnDefinition = "UUID")
    private Cas cas;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RasporedSodrziCasId implements Serializable {

        @Column(name = "raspored_Id")
        private UUID rasporedId;

        @Column(name = "cas_Id")
        private UUID casId;
    }
}
