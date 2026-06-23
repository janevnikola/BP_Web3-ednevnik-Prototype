package com.nikola.web3ednevnikbackend.dto.payments.mappers;

import com.nikola.web3ednevnikbackend.dto.payments.PlakjanjeResponseDTO;
import com.nikola.web3ednevnikbackend.dto.payments.SoopstenieZaPlakjanjeResponseDTO_blagajnik;
import com.nikola.web3ednevnikbackend.model.enums.StatusPlakjanje;
import com.nikola.web3ednevnikbackend.model.enums.soopstenieZaPlakjanjeStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class PlakjanjeMapper {


    public PlakjanjeResponseDTO toDto(Object[] row) {
        if (row == null ) {
            return null;
        }
        if (row.length == 1 && row[0] instanceof Object[]) {
            row = (Object[]) row[0];
        }

        PlakjanjeResponseDTO dto = new PlakjanjeResponseDTO();

        dto.setId((UUID) row[0]);

        dto.setStatus(StatusPlakjanje.valueOf((String) row[1]));

        dto.setTxHash((String) row[2]);
        dto.setIznos((BigDecimal) row[3]);
        dto.setValuta((String) row[4]);


        dto.setPlatenoNa(((LocalDateTime) row[5]).toInstant(ZoneOffset.UTC));

        dto.setRoditelId((UUID) row[6]);

        dto.setSoopstenieId((UUID) row[7]);


        dto.setCreatedAt(((LocalDateTime) row[8]).toInstant(ZoneOffset.UTC));
        dto.setImeRoditel((String) row[9]);
        dto.setPrezimeRoditel((String) row[10]);

        return dto;
    }

    public List<PlakjanjeResponseDTO> toDtoList(List<Object[]> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ArrayList<>();
        }

        List<PlakjanjeResponseDTO> result = new ArrayList<>();
        for (Object[] row : rows) {
            //unwrapping
            Object[] actualRow = (row.length == 1 && row[0] instanceof Object[])
                    ? (Object[]) row[0]
                    : row;

            PlakjanjeResponseDTO dto = toDto(actualRow);
            if (dto != null) {
                result.add(dto);
            }
        }

        return result;
    }
}