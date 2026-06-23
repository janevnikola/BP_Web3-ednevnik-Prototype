package com.nikola.web3ednevnikbackend.dto.payments.mappers;

import com.nikola.web3ednevnikbackend.dto.payments.SubmitTxResponseDTO;
import com.nikola.web3ednevnikbackend.model.enums.StatusPlakjanje;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TxResponseMapper {


    public SubmitTxResponseDTO toDto(Object[] row) {
        if (row == null) {
            return null;
        }
        if (row.length == 1 && row[0] instanceof Object[]) {
            row = (Object[]) row[0];
        }

        SubmitTxResponseDTO dto = new SubmitTxResponseDTO();

        dto.setId((UUID) row[0]);
        dto.setTxHash((String) row[1]);
        dto.setStatus(StatusPlakjanje.valueOf((String) row[2]));

        return dto;
    }
}
