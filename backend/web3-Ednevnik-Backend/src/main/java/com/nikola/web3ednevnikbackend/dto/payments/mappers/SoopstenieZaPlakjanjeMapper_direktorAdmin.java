package com.nikola.web3ednevnikbackend.dto.payments.mappers;

import com.nikola.web3ednevnikbackend.dto.payments.SoopstenieZaPlakjanjeResponseDTO_direktorAdmin;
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
public class SoopstenieZaPlakjanjeMapper_direktorAdmin {


    public static SoopstenieZaPlakjanjeResponseDTO_direktorAdmin toDto(Object[] row) {
        if (row == null) {
            return null;
        }
        if (row.length == 1 && row[0] instanceof Object[]) {
            row = (Object[]) row[0];
        }


        SoopstenieZaPlakjanjeResponseDTO_direktorAdmin dto = new SoopstenieZaPlakjanjeResponseDTO_direktorAdmin();

        dto.setId((UUID) row[0]);
        dto.setNaslov((String) row[1]);
        dto.setSodrzina((String) row[2]);
        dto.setIznos((BigDecimal) row[3]);
        dto.setValuta((String) row[4]);


            dto.setRokZaPlakjanje(((LocalDate) row[5]));


        dto.setStatus(soopstenieZaPlakjanjeStatus.valueOf((String) row[6]));

        dto.setActive((Boolean) row[7]);
        // Konverzija od Timestamp vo Instant

            dto.setCreatedAt(((LocalDateTime) row[8]).toInstant(ZoneOffset.UTC));

        dto.setBlagajnikId((UUID) row[9]);

        dto.setDirektorId(row[10] != null ? (UUID) row[10] : null);
        //broj na plakjanja za sega ne mora

        dto.setDirektorIme((String) row[11]);

        dto.setDirektorPrezime((String) row[12]);

        return dto;
    }

    public static List<SoopstenieZaPlakjanjeResponseDTO_direktorAdmin> toDtoList(List<Object[]> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ArrayList<>();
        }

        List<SoopstenieZaPlakjanjeResponseDTO_direktorAdmin> result = new ArrayList<>();
        for (Object[] row : rows) {
            Object[] actualRow = (row.length == 1 && row[0] instanceof Object[])
                    ? (Object[]) row[0]
                    : row;
            SoopstenieZaPlakjanjeResponseDTO_direktorAdmin dto = toDto(row);
            if (dto != null) {
                result.add(dto);
            }
        }
        for (Object[] row : rows) {
            System.out.println("row length before unwrap: " + row.length);
            System.out.println("row[0] type: " + row[0].getClass().getName());

            Object[] actualRow = (row.length == 1 && row[0] instanceof Object[])
                    ? (Object[]) row[0]
                    : row;

            System.out.println("actualRow length after unwrap: " + actualRow.length);
            for (int i = 0; i < actualRow.length; i++) {
                System.out.println("actualRow[" + i + "] = " + actualRow[i] + " | type: " + (actualRow[i] != null ? actualRow[i].getClass().getName() : "NULL"));
            }

            SoopstenieZaPlakjanjeResponseDTO_direktorAdmin dto = toDto(actualRow);
            System.out.println("dto is null: " + (dto == null));
        }
        return result;
    }
}
