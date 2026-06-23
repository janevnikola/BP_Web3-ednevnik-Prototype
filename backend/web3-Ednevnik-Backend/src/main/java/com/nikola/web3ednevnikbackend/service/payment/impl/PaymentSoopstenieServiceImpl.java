package com.nikola.web3ednevnikbackend.service.payment.impl;

import com.nikola.web3ednevnikbackend.dto.payments.*;
import com.nikola.web3ednevnikbackend.dto.payments.mappers.SoopstenieZaPlakjanjeMapper_BLAGAJNIK;
import com.nikola.web3ednevnikbackend.dto.payments.mappers.SoopstenieZaPlakjanjeMapper_RODITEL;

import com.nikola.web3ednevnikbackend.dto.payments.mappers.SoopstenieZaPlakjanjeMapper_direktorAdmin;
import com.nikola.web3ednevnikbackend.repository.paymentsRepository.SoopstenieZaPlakjanjeRepository;
import com.nikola.web3ednevnikbackend.service.payment.PaymentSoopstenieService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.nikola.web3ednevnikbackend.model.enums.soopstenieZaPlakjanjeStatus;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;


@Service
@Slf4j
public class PaymentSoopstenieServiceImpl implements PaymentSoopstenieService {
    private final SoopstenieZaPlakjanjeMapper_BLAGAJNIK soopstenieZaPlakjanjeMapperBlagajnik;
    private final SoopstenieZaPlakjanjeRepository soopstenieZaPlakjanjeRepository;
    private final SoopstenieZaPlakjanjeMapper_RODITEL SoopstenieZaPlakjanjeMapper_roditel;
    private final SoopstenieZaPlakjanjeMapper_direktorAdmin soopstenieZaPlakjanjeMapper_direktorAdmin;
    private final SoopstenieZaPlakjanjeMapper_RODITEL soopstenieZaPlakjanjeMapper_roditel;

    public PaymentSoopstenieServiceImpl(SoopstenieZaPlakjanjeMapper_BLAGAJNIK soopstenieZaPlakjanjeMapperBlagajnik, SoopstenieZaPlakjanjeRepository soopstenieZaPlakjanjeRepository, SoopstenieZaPlakjanjeMapper_RODITEL SoopstenieZaPlakjanjeMapper_roditel, SoopstenieZaPlakjanjeMapper_direktorAdmin soopstenieZaPlakjanjeMapper_direktorAdmin, SoopstenieZaPlakjanjeMapper_RODITEL soopstenieZaPlakjanjeMapperRoditel) {
        this.soopstenieZaPlakjanjeMapperBlagajnik = soopstenieZaPlakjanjeMapperBlagajnik;
        this.soopstenieZaPlakjanjeRepository = soopstenieZaPlakjanjeRepository;
        this.SoopstenieZaPlakjanjeMapper_roditel = SoopstenieZaPlakjanjeMapper_roditel;
        this.soopstenieZaPlakjanjeMapper_direktorAdmin = soopstenieZaPlakjanjeMapper_direktorAdmin;
        soopstenieZaPlakjanjeMapper_roditel = soopstenieZaPlakjanjeMapperRoditel;
    }

    @Override
    public List<SoopstenieZaPlakjanjeResponseDTO_roditel> getAllActiveSoopstenijaZaPlakjanje_RoditelView(UUID roditelId) {

        List<Object[]> results = soopstenieZaPlakjanjeRepository.getAllActiveSoopstenijaZaPlakjanje_Roditel_VIEW(roditelId);

        return SoopstenieZaPlakjanjeMapper_roditel.toDtoList(results);
    }

    @Override
    public List<SoopstenieZaPlakjanjeResponseDTO_blagajnik> getAllActiveSoopstenijaZaPlakjanje_BlagajnikView(UUID blagajnikId) {
        List<Object[]> results = soopstenieZaPlakjanjeRepository.getAllActiveSoopstenijaZaPlakjanje_Blagajnik_VIEW(blagajnikId);

        return soopstenieZaPlakjanjeMapperBlagajnik.toDtoList(results);
    }

    @Override
    public void createSoopstenieZaPlakjanje(SoopstenieZaPlakjanjeRequestDTO soopstenieZaPlakjanjeRequestDTO) {


        if (soopstenieZaPlakjanjeRepository.existsByNaslov(soopstenieZaPlakjanjeRequestDTO.getNaslov())) {
            throw new IllegalArgumentException("Soopstenieto za plakjanje postoi");
        }
        this.soopstenieZaPlakjanjeRepository.createSoopstenieZaPlakjanje(
                soopstenieZaPlakjanjeRequestDTO.getNaslov(),
                soopstenieZaPlakjanjeRequestDTO.getSodrzina(),
                soopstenieZaPlakjanjeRequestDTO.getIznos(),
                soopstenieZaPlakjanjeRequestDTO.getValuta(),
                soopstenieZaPlakjanjeRequestDTO.getRokZaPlakjanje(),
                soopstenieZaPlakjanjeStatus.PENDING.name(),
                soopstenieZaPlakjanjeRequestDTO.getSozdadenoOdBlagajnikId(),
                true
        );


    }

    @Override
    public void rejectSoopstenieByDirektorAdmin(UUID soopstenieId, ApproveAndRejectSoopstenieZaPlakjanjeRequestDTO approveSoopstenieZaPlakjanjeRequestDTO) {
        if (soopstenieId == null) {
            throw new IllegalArgumentException("Soopstenieto za plakjanje id is null");
        }
        Object[] result = this.soopstenieZaPlakjanjeRepository.findSoopstenieZa_PlakjanjeById_DirektorAdmin(soopstenieId);
        System.out.println(Arrays.toString(result));
        SoopstenieZaPlakjanjeResponseDTO_direktorAdmin soopstenie = soopstenieZaPlakjanjeMapper_direktorAdmin.toDto(result);
        System.out.println(soopstenie.toString());
        if (soopstenie.getId() == null) {
            throw new IllegalArgumentException("Soopstenieto za plakjanje id is null");
        }
        this.soopstenieZaPlakjanjeRepository.odbijSoopstenieZaPlakjanje(soopstenieId, approveSoopstenieZaPlakjanjeRequestDTO.getDirektorId(), "REJECTED");

    }

    @Override
    public void approveSoopstenieByDirektorAdmin(UUID soopstenieId, @Valid ApproveAndRejectSoopstenieZaPlakjanjeRequestDTO approveSoopstenieZaPlakjanjeRequestDTO) {
        if (soopstenieId == null) {
            throw new IllegalArgumentException("Soopstenieto za plakjanje id is null");
        }
        System.out.println("Looking for soopstenija with id: {}" + soopstenieId);
        Object[] result = this.soopstenieZaPlakjanjeRepository.findSoopstenieZa_PlakjanjeById_DirektorAdmin(soopstenieId);

        SoopstenieZaPlakjanjeResponseDTO_direktorAdmin soopstenie = soopstenieZaPlakjanjeMapper_direktorAdmin.toDto(result);

        if (soopstenie.getId() == null) {
            throw new IllegalArgumentException("Soopstenieto za plakjanje id is null");
        }
        this.soopstenieZaPlakjanjeRepository.odobriSoopstenieZaPlakjanje(soopstenieId, approveSoopstenieZaPlakjanjeRequestDTO.getDirektorId(), "APPROVED");
    }

    @Override
    public SoopstenieZaPlakjanjeResponseDTO_roditel findSoopstenieZaPlakjanjeById(UUID soopstenieId) {
        if (soopstenieId == null) {
            throw new IllegalArgumentException("Soopstenieto za plakjanje id is null");
        }


        Object raw = this.soopstenieZaPlakjanjeRepository
                .findSoopstenieZa_PlakjanjeById_Roditel(soopstenieId);


        log.info("RAW result type: {}", raw == null ? "NULL" : raw.getClass().getName());
        log.info("RAW result value: {}", raw);

        if (raw == null) {
            throw new EntityNotFoundException("Соопштение не е пронајдено: " + soopstenieId);
        }

        Object[] result = (Object[]) raw;
        log.info("Array length: {}", result.length);
        for (int i = 0; i < result.length; i++) {
            log.info("row[{}] = {} ({})", i, result[i], result[i] == null ? "null" : result[i].getClass().getName());
        }
        return soopstenieZaPlakjanjeMapper_roditel.toDto(result);
    }

    @Override
    public List<SoopstenieZaPlakjanjeResponseDTO_direktorAdmin> getAllSoopstenijaZaPlakjanje_direktorAdmin(String status) {

        List<Object[]> results = soopstenieZaPlakjanjeRepository.getAllActiveSoopstenijaZaPlakjanje_DirektorAdmin_VIEW(status);

        List<SoopstenieZaPlakjanjeResponseDTO_direktorAdmin> listaZaVrakjanje = SoopstenieZaPlakjanjeMapper_direktorAdmin.toDtoList(results);
        System.out.println(results.size());
        return listaZaVrakjanje;
    }

    @Override
    public List<SoopstenieZaPlakjanjeResponseDTO_roditel> getAllApprovedSoopstenija() {
        List<Object[]> results = soopstenieZaPlakjanjeRepository.getAllApprovedSoopstenija();

        List<SoopstenieZaPlakjanjeResponseDTO_roditel> listaZaVrakjanje = SoopstenieZaPlakjanjeMapper_roditel.toDtoList(results);
        return listaZaVrakjanje;
    }
}
