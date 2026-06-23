package com.nikola.web3ednevnikbackend.dto.payments;

import com.nikola.web3ednevnikbackend.model.enums.StatusPlakjanje;
import lombok.Data;

import java.util.UUID;

@Data
public class SubmitTxResponseDTO {
    private UUID id;
  private  String txHash;
    private StatusPlakjanje status;
}
