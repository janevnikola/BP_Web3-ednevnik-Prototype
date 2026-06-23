package com.nikola.web3ednevnikbackend.service.payment.impl;

import com.nikola.web3ednevnikbackend.dto.payments.*;
import com.nikola.web3ednevnikbackend.dto.payments.mappers.CreatedPaymentMapper;
import com.nikola.web3ednevnikbackend.dto.payments.mappers.PlakjanjeMapper;
import com.nikola.web3ednevnikbackend.dto.payments.mappers.TxResponseMapper;
import com.nikola.web3ednevnikbackend.dto.users.RoditelResponseDTO;
import com.nikola.web3ednevnikbackend.model.enums.StatusPlakjanje;
import com.nikola.web3ednevnikbackend.model.enums.soopstenieZaPlakjanjeStatus;
import com.nikola.web3ednevnikbackend.repository.paymentsRepository.PlakjanjeRepository;
import com.nikola.web3ednevnikbackend.repository.paymentsRepository.SoopstenieZaPlakjanjeRepository;
import com.nikola.web3ednevnikbackend.service.payment.BlockchainValidationService;
import com.nikola.web3ednevnikbackend.service.payment.PaymentSoopstenieService;
import com.nikola.web3ednevnikbackend.service.payment.PlakjanjeService;
import com.nikola.web3ednevnikbackend.service.users.RoditelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static com.nikola.web3ednevnikbackend.service.payment.impl.BlockchainValidationServiceImpl.MIN_CONFIRMATIONS;

@Slf4j
@Service
public class PlakjanjeServiceImpl implements PlakjanjeService {

    private final PlakjanjeRepository plakjanjeRepository;
    private final SoopstenieZaPlakjanjeRepository soopstenieZaPlakjanjeRepository;
    private final BlockchainValidationService blockchainValidationService;
    private final PaymentSoopstenieService paymentSoopstenieService;
    private final RoditelService roditelService;
    private final CreatedPaymentMapper createdPaymentMapper;
    private final PlakjanjeMapper plakjanjeMapper;
    private final TxResponseMapper txResponseMapper;

    public PlakjanjeServiceImpl(
            PlakjanjeRepository plakjanjeRepository,
            SoopstenieZaPlakjanjeRepository soopstenieZaPlakjanjeRepository,
            BlockchainValidationService blockchainValidationService,
            PaymentSoopstenieService paymentSoopstenieService,
            RoditelService roditelService,
            CreatedPaymentMapper createdPaymentMapper,
            PlakjanjeMapper plakjanjeMapper,
            TxResponseMapper txResponseMapper
    ) {
        this.plakjanjeRepository = plakjanjeRepository;
        this.soopstenieZaPlakjanjeRepository = soopstenieZaPlakjanjeRepository;
        this.blockchainValidationService = blockchainValidationService;
        this.paymentSoopstenieService = paymentSoopstenieService;
        this.roditelService = roditelService;
        this.createdPaymentMapper = createdPaymentMapper;
        this.plakjanjeMapper = plakjanjeMapper;
        this.txResponseMapper = txResponseMapper;
    }



    @Override
    @Transactional
    public PlakjanjeCreatedResponseDTO createPayment(CreatePaymentRequestDTO dto) {

        SoopstenieZaPlakjanjeResponseDTO_roditel soopstenie =
                paymentSoopstenieService.findSoopstenieZaPlakjanjeById(dto.getSoopstenieId());

        if (soopstenie.getStatus() != soopstenieZaPlakjanjeStatus.APPROVED) {
            throw new IllegalStateException(
                    "Соопштението не е одобрено. Тековен статус: " + soopstenie.getStatus());
        }

        if (plakjanjeRepository.existsByPlatenoOdRoditelIdAndSoopstenieZaPlakjanjeId(
                dto.getRoditelId(), dto.getSoopstenieId())) {
            throw new IllegalStateException(
                    "Родителот веќе има плаќање за ова соопштение.");
        }

        UUID paymentId = plakjanjeRepository.createPaymentInDB(
                StatusPlakjanje.KREIRANO.name(),
                null,
                soopstenie.getValuta(),
                null,
                soopstenie.getIznos(),
                dto.getRoditelId(),
                soopstenie.getId(),
                LocalDateTime.now()
        );

        Object[] rawResult = plakjanjeRepository.findCreatedPlakjanjeById(paymentId);
        return createdPaymentMapper.toDto(rawResult);
    }


    @Override
    @Transactional
    public void submitTransactionHash(UUID paymentId, SubmitTXHashRequestDTO dto) {

        PlakjanjeProjection projection = plakjanjeRepository.findPlakjanjeWithTxAndStatus(paymentId);

        if (projection == null) {
            throw new IllegalArgumentException("Плаќањето не постои: " + paymentId);
        }

        StatusPlakjanje currentStatus = StatusPlakjanje.valueOf(projection.getStatus());
        if (currentStatus != StatusPlakjanje.KREIRANO) {
            throw new IllegalStateException(
                    "Само KREIRANO плаќање може да прима tx hash. Тековен: " + currentStatus);
        }

       //obelezuvame kako TX_SUBMITED
        plakjanjeRepository.updatePlakjanjeWithTxHashStatusAndPlatenoNa(
                paymentId,
                dto.getTxHash(),
                StatusPlakjanje.TX_SUBMITTED.name(),
                LocalDateTime.now()
        );

        log.info("Tx hash {} поднесен за плаќање {} → TX_SUBMITTED", dto.getTxHash(), paymentId);


        Object[] raw = plakjanjeRepository.findPlakjanjeById(paymentId);
        PlakjanjeResponseDTO updatedPayment = plakjanjeMapper.toDto(raw);
        validateAndApprove(updatedPayment);
    }



    @Override
    @Transactional
    public void validatePayment(UUID paymentId) {

        Object[] rawResult = plakjanjeRepository.findPlakjanjeById(paymentId);
        PlakjanjeResponseDTO plakjanje = plakjanjeMapper.toDto(rawResult);

        if (plakjanje == null) {
            throw new IllegalArgumentException("Плаќањето не постои: " + paymentId);
        }

        // Only TX_SUBMITTED payments can be retried
        if (plakjanje.getStatus() != StatusPlakjanje.TX_SUBMITTED) {
            throw new IllegalStateException(
                    "Само TX_SUBMITTED плаќање може да се валидира повторно. Тековен: "
                            + plakjanje.getStatus());
        }

        validateAndApprove(plakjanje);
    }


    public void validateAndApprove(PlakjanjeResponseDTO plakjanje) {

        RoditelResponseDTO roditel = roditelService.getRoditelById(plakjanje.getRoditelId());
        String walletAddress = roditel.getMetamusk_adresa();

        if (walletAddress == null || walletAddress.isBlank()) {
            throw new IllegalStateException(
                    "Wallet адресата на родителот не е пронајдена за плаќање: " + plakjanje.getId());
        }

        boolean isValid = blockchainValidationService.validateTransaction(
                plakjanje.getTxHash(),
                plakjanje.getIznos(),
                walletAddress
        );

        if (isValid) {
            log.info("Плаќање {} валидирано → ODOBRENO", plakjanje.getId());
            plakjanjeRepository.updatePlakjanjeStatus(plakjanje.getId(), StatusPlakjanje.ODOBRENO.name());
            completePayment(plakjanje.getId());
            return;
        }



        int confirmations = blockchainValidationService.getConfirmations(plakjanje.getTxHash());

        if (confirmations == 0) {
            // Not yet mined — leave as TX_SUBMITTED for retry
            log.warn("Плаќање {} уште не е рударено (TX_SUBMITTED)", plakjanje.getId());

        } else if (confirmations < MIN_CONFIRMATIONS) {
            // Mined but not enough confirmations yet — leave as TX_SUBMITTED for retry
            log.warn("Плаќање {} има само {} confirmations, потребни {} (TX_SUBMITTED)",
                    plakjanje.getId(), confirmations, MIN_CONFIRMATIONS);

        } else {
            // Enough confirmations but something else is wrong (wrong amount, receiver, reverted)
            log.warn("Плаќање {} → FAILED (трансакцијата постои но не е валидна)", plakjanje.getId());
            plakjanjeRepository.updatePlakjanjeStatus(plakjanje.getId(), StatusPlakjanje.FAILED.name());
        }
    }



    @Transactional
    public void completePayment(UUID paymentId) {

        Object[] rawResult = plakjanjeRepository.findPlakjanjeById(paymentId);
        PlakjanjeResponseDTO plakjanje = plakjanjeMapper.toDto(rawResult);

        if (plakjanje == null) {
            throw new IllegalArgumentException("Плаќањето не постои: " + paymentId);
        }

        if (plakjanje.getStatus() != StatusPlakjanje.ODOBRENO) {
            throw new IllegalStateException(
                    "Само ODOBRENO плаќање може да се финализира. Тековен: " + plakjanje.getStatus());
        }

        plakjanjeRepository.updatePlakjanjeWithStatusAndPlatenoNa(
                plakjanje.getId(),
                "ZAVRSENO",
                LocalDateTime.now()
        );

        log.info("Плаќање {} финализирано → ZAVRSENO", paymentId);
    }



    @Override
    @Transactional(readOnly = true)
    public List<PlakjanjeResponseDTO> getByRoditel(UUID roditelId) {
        List<Object[]> rawResult = plakjanjeRepository.findAllByRoditelId(roditelId);
        return plakjanjeMapper.toDtoList(rawResult);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlakjanjeResponseDTO> getBySoopstenie(UUID soopstenieId) {
        List<Object[]> rawResult = plakjanjeRepository.findAllBySoopstenieId(soopstenieId);
        return plakjanjeMapper.toDtoList(rawResult);
    }
}