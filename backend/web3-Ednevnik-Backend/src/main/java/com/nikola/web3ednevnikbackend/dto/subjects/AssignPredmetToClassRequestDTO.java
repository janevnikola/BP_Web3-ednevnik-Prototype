package com.nikola.web3ednevnikbackend.dto.subjects;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class AssignPredmetToClassRequestDTO {

    private UUID predmetId;
}
