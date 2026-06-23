package com.nikola.web3ednevnikbackend.dto.payments;


import com.nikola.web3ednevnikbackend.model.enums.StatusPlakjanje;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class PlakjanjeCreatedResponseDTO {

    private UUID id;
    private StatusPlakjanje status;
    private BigDecimal iznos;
    private String valuta;
}
