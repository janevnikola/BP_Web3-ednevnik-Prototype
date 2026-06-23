package com.nikola.web3ednevnikbackend.service.payment;

import com.nikola.web3ednevnikbackend.dto.payments.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface PaymentSoopstenieService {
    List<SoopstenieZaPlakjanjeResponseDTO_blagajnik> getAllActiveSoopstenijaZaPlakjanje_BlagajnikView(UUID blagajnikId);
     List<SoopstenieZaPlakjanjeResponseDTO_roditel> getAllActiveSoopstenijaZaPlakjanje_RoditelView(UUID roditelId);
     void createSoopstenieZaPlakjanje(SoopstenieZaPlakjanjeRequestDTO soopstenieZaPlakjanjeRequestDTO);
    void rejectSoopstenieByDirektorAdmin(UUID soopstenieId, @Valid ApproveAndRejectSoopstenieZaPlakjanjeRequestDTO approveSoopstenieZaPlakjanjeRequestDTO);

    void approveSoopstenieByDirektorAdmin(UUID soopstenieId, @Valid ApproveAndRejectSoopstenieZaPlakjanjeRequestDTO approveSoopstenieZaPlakjanjeRequestDTO);
    SoopstenieZaPlakjanjeResponseDTO_roditel findSoopstenieZaPlakjanjeById(UUID  soopstenieId);

    List<SoopstenieZaPlakjanjeResponseDTO_direktorAdmin> getAllSoopstenijaZaPlakjanje_direktorAdmin(String soopstenieZaPlakjanjeStatus);

    List<SoopstenieZaPlakjanjeResponseDTO_roditel> getAllApprovedSoopstenija();
}
