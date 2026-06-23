package com.nikola.web3ednevnikbackend.service.payment;

import com.nikola.web3ednevnikbackend.dto.payments.CreatePaymentRequestDTO;
import com.nikola.web3ednevnikbackend.dto.payments.PlakjanjeCreatedResponseDTO;
import com.nikola.web3ednevnikbackend.dto.payments.PlakjanjeResponseDTO;
import com.nikola.web3ednevnikbackend.dto.payments.SubmitTXHashRequestDTO;
import com.nikola.web3ednevnikbackend.model.payments.Plakjanje;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.UUID;

public interface PlakjanjeService {

    PlakjanjeCreatedResponseDTO createPayment(CreatePaymentRequestDTO createPaymentRequestDTO);
    void submitTransactionHash(UUID paymentId, SubmitTXHashRequestDTO submitTXHashRequestDTO);
    void validatePayment(UUID paymentId);
    void validateAndApprove(PlakjanjeResponseDTO plakjanje);
     void completePayment(UUID paymentId);
    List<PlakjanjeResponseDTO> getByRoditel(UUID roditelId);
    List<PlakjanjeResponseDTO> getBySoopstenie(UUID soopstenieId);
}
