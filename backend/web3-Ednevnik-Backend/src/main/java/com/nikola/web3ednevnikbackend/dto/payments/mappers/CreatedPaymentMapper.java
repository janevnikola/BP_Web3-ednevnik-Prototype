package com.nikola.web3ednevnikbackend.dto.payments.mappers;


import com.nikola.web3ednevnikbackend.dto.payments.PlakjanjeCreatedResponseDTO;
import com.nikola.web3ednevnikbackend.dto.payments.PlakjanjeResponseDTO;
import com.nikola.web3ednevnikbackend.model.enums.StatusPlakjanje;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;
//
//private UUID id;
//private StatusPlakjanje status;
//private BigDecimal iznos;
//private String valuta;

@Component
public class CreatedPaymentMapper {


    public PlakjanjeCreatedResponseDTO toDto(Object[] row) {
        if (row == null ) {
            return null;
        }
        if (row.length == 1 && row[0] instanceof Object[]) {
            row = (Object[]) row[0];
        }

        PlakjanjeCreatedResponseDTO dto = new PlakjanjeCreatedResponseDTO();

        dto.setId((UUID) row[0]);
        dto.setStatus(StatusPlakjanje.valueOf((String) row[1]));
        dto.setIznos((BigDecimal) row[2]);
        dto.setValuta((String) row[3]);
        return dto;
    }
}
