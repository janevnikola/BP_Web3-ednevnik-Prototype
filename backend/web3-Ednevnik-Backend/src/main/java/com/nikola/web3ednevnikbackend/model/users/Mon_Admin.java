package com.nikola.web3ednevnikbackend.model.users;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name="mon_admin")
@Data
public class Mon_Admin {
    @Id
    private UUID id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Admin_User adminUser;
    @Column(name = "active", nullable = false)
    private Boolean active = true;
}
