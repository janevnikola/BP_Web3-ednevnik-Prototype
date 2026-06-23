package com.nikola.web3ednevnikbackend.dto.payments.mappers;

import com.nikola.web3ednevnikbackend.dto.payments.SoopstenieZaPlakjanjeResponseDTO_roditel;
import com.nikola.web3ednevnikbackend.model.enums.soopstenieZaPlakjanjeStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class SoopstenieZaPlakjanjeMapper_RODITEL {

    public SoopstenieZaPlakjanjeResponseDTO_roditel toDto(Object[] row) {

        if (row.length == 1 && row[0] instanceof Object[]) {
            row = (Object[]) row[0];
        }
        if (row == null || row.length < 10) {
            return null;
        }

        SoopstenieZaPlakjanjeResponseDTO_roditel dto = new SoopstenieZaPlakjanjeResponseDTO_roditel();

        dto.setId((UUID) row[0]);
        dto.setNaslov((String) row[1]);
        dto.setSodrzina((String) row[2]);
        dto.setIznos((BigDecimal) row[3]);
        dto.setValuta((String) row[4]);

        dto.setRokZaPlakjanje(((LocalDate) row[5]));


        dto.setStatus(soopstenieZaPlakjanjeStatus.valueOf((String) row[6]));

        dto.setCreatedAt(((LocalDateTime) row[7]).toInstant(ZoneOffset.UTC));
        dto.setBlagajnikIme((String) row[8]);
        dto.setBlagajnikPrezime((String) row[9]);


        return dto;
    }

    public List<SoopstenieZaPlakjanjeResponseDTO_roditel> toDtoList(List<Object[]> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ArrayList<>();
        }

        List<SoopstenieZaPlakjanjeResponseDTO_roditel> result = new ArrayList<>();
        for (Object[] row : rows) {
            Object[] actualRow = (row.length == 1 && row[0] instanceof Object[])
                    ? (Object[]) row[0]
                    : row;
            SoopstenieZaPlakjanjeResponseDTO_roditel dto = toDto(row);
            if (dto != null) {
                result.add(dto);
            }
        }
        return result;
    }
}