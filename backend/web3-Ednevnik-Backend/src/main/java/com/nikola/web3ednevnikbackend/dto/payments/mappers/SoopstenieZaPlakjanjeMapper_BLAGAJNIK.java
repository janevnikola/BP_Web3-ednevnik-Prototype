package com.nikola.web3ednevnikbackend.dto.payments.mappers;

import com.nikola.web3ednevnikbackend.dto.payments.SoopstenieZaPlakjanjeResponseDTO_blagajnik;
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
public class SoopstenieZaPlakjanjeMapper_BLAGAJNIK {


    public SoopstenieZaPlakjanjeResponseDTO_blagajnik toDto(Object[] row) {
        if (row == null || row.length < 11) {
            return null;
        }

        SoopstenieZaPlakjanjeResponseDTO_blagajnik dto = new SoopstenieZaPlakjanjeResponseDTO_blagajnik();

        dto.setId((UUID) row[0]);
        dto.setNaslov((String) row[1]);
        dto.setSodrzina((String) row[2]);
        dto.setIznos((BigDecimal) row[3]);
        dto.setValuta((String) row[4]);


        dto.setRokZaPlakjanje(((LocalDate) row[5]));



        dto.setStatus(soopstenieZaPlakjanjeStatus.valueOf((String) row[6]));


        dto.setActive((Boolean) row[7]);

        dto.setCreatedAt(((LocalDateTime) row[8]).toInstant(ZoneOffset.UTC));

        dto.setBlagajnikId((UUID) row[9]);

        dto.setDirektorId((UUID) row[10]);

        return dto;
    }

    public List<SoopstenieZaPlakjanjeResponseDTO_blagajnik> toDtoList(List<Object[]> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ArrayList<>();
        }

        List<SoopstenieZaPlakjanjeResponseDTO_blagajnik> result = new ArrayList<>();
        for (Object[] row : rows) {
            //unwrapping
            Object[] actualRow = (row.length == 1 && row[0] instanceof Object[])
                    ? (Object[]) row[0]
                    : row;

            SoopstenieZaPlakjanjeResponseDTO_blagajnik dto = toDto(actualRow);
            if (dto != null) {
                result.add(dto);
            }
        }

        return result;
    }
}