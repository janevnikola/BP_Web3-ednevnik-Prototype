package com.nikola.web3ednevnikbackend.dto.classes;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class ChangeRasporedForClassRequestDTO {
    private UUID rasporedId;
}
