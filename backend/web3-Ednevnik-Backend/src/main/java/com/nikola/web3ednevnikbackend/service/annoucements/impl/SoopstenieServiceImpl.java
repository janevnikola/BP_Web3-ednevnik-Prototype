package com.nikola.web3ednevnikbackend.service.annoucements.impl;

import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieRequestDTO;
import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieResponseDTO;
import com.nikola.web3ednevnikbackend.repository.annoucements.SoopstenieRepository;
import com.nikola.web3ednevnikbackend.service.annoucements.SoopstenieService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SoopstenieServiceImpl implements SoopstenieService {

    private final SoopstenieRepository soopstenieRepository;

    public SoopstenieServiceImpl(SoopstenieRepository soopstenieRepository) {
        this.soopstenieRepository = soopstenieRepository;
    }

    @Override
    public List<SoopstenieResponseDTO> getAllSoopstenija() {
        return this.soopstenieRepository.findAllSoopstenija();
    }

    @Override
    public SoopstenieResponseDTO getSoopstenieById(UUID id) {
        if(id == null){
            throw new IllegalArgumentException("Soopstenie id can`t be null");
        }
        return this.soopstenieRepository.findSoopstenieById(id);
    }

    @Override
    public void createSoopstenie(SoopstenieRequestDTO soopstenieRequestDTO) {

        SoopstenieResponseDTO soopstenieResponseDTO = this.soopstenieRepository.findSoopstenieByParams(
          soopstenieRequestDTO.getNaslov(),
                soopstenieRequestDTO.getKreiranoNa(),
                soopstenieRequestDTO.getZaKlasId(),
                soopstenieRequestDTO.getPostiranoOdId()
        );
        if(soopstenieResponseDTO != null){
            throw  new IllegalArgumentException("Soopstenieto postoi");
        }
        this.soopstenieRepository.createSoopstenie(soopstenieRequestDTO.getNaslov(),
                soopstenieRequestDTO.getSodrzina(),
                soopstenieRequestDTO.getKreiranoNa(),
                soopstenieRequestDTO.getZaKlasId(),
                soopstenieRequestDTO.getPostiranoOdId(),
                true
                );
    }

    @Override
    public void deleteSoopstenie(UUID id) {
        if(id == null){
            throw new IllegalArgumentException("Soopstenie id can`t be null");
        }
        this.soopstenieRepository.deleteSoopstenieByIdButKeepHisRecords(id);
    }
}
