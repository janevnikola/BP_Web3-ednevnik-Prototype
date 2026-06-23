package com.nikola.web3ednevnikbackend.dto.payments;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class ApproveAndRejectSoopstenieZaPlakjanjeRequestDTO {

    private UUID direktorId;
}
