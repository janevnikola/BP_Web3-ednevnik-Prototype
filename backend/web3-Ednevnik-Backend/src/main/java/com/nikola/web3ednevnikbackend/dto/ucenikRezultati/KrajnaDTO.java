package com.nikola.web3ednevnikbackend.dto.ucenikRezultati;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class KrajnaDTO {
    private Integer ocenka;
    private String tip; // POLUGODISNA / GODISNA
}
