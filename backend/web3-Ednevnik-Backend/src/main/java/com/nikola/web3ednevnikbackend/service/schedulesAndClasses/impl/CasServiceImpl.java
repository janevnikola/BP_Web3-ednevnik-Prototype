package com.nikola.web3ednevnikbackend.service.schedulesAndClasses.impl;

import com.nikola.web3ednevnikbackend.dto.schedules.CasRequestDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedResponseDTO;
import com.nikola.web3ednevnikbackend.model.schedulesAndClasses.RasporedSodrzi_Cas;
import com.nikola.web3ednevnikbackend.repository.schedulesAndClassesRepositories.CasRepository;
import com.nikola.web3ednevnikbackend.repository.schedulesAndClassesRepositories.RasporedSodrzi_CasRepository;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.CasService;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.RasporedService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CasServiceImpl implements CasService {
    private final CasRepository casRepository;
    private final RasporedService rasporedService;
    private final RasporedSodrzi_CasRepository rasporedSodrziCasRepository;

    public CasServiceImpl(CasRepository casRepository, RasporedService rasporedService, RasporedSodrzi_CasRepository rasporedSodrziCasRepository) {
        this.casRepository = casRepository;
        this.rasporedService = rasporedService;
        this.rasporedSodrziCasRepository = rasporedSodrziCasRepository;
    }

    @Override
    public List<CasResponseDTO> getAllCasovi() {
        return this.casRepository.findAllCasovi();
    }

    @Override
    public CasResponseDTO getCasById(UUID id) {
        if(id == null){
            throw new IllegalArgumentException("Cas id cant be null");
        }
        return this.casRepository.findCasById(id);
    }

    @Override
    public CasResponseDTO createCas(CasRequestDTO casRequestDTO) {
        UUID casId = this.casRepository.createCasAndReturnId(casRequestDTO.getIme(), casRequestDTO.getReden_cas(),casRequestDTO.getPredmet_Id(),true,casRequestDTO.getDenVo_Nedelata());
       CasResponseDTO casResponseDTO = this.casRepository.findCasById(casId);
        return casResponseDTO;
    }

    @Override
    public List<CasResponseDTO> getCasoviInRaspored(UUID rasporedId) {
        rasporedService.getRasporedById(rasporedId);
        return this.rasporedSodrziCasRepository.najdiGiSiteCasoviZaDadenRasporedId(rasporedId);
    }

    @Override
    public void addCasVoRaspored(UUID rasporedId, UUID casId) {
        if(rasporedId == null || casId == null){
            throw new IllegalArgumentException("Raspored id or Cas id is null");
        }

        RasporedResponseDTO rasporedResponseDTO = this.rasporedService.getRasporedById(rasporedId);
        if(rasporedResponseDTO == null){
            throw new IllegalArgumentException("Raspored doesnt exist");
        }

        if (!rasporedResponseDTO.getActive()) {
            throw new IllegalStateException("Raspored is inactive");
        }
        CasResponseDTO casResponseDTO = this.casRepository.findCasById(casId);
        if(casResponseDTO == null){
            throw new IllegalArgumentException("Cas doesnt exist");
        }
        if (!casResponseDTO.getActive()) {
            throw new IllegalStateException("Cas is inactive");
        }

        RasporedSodrzi_Cas casExistInRaspored = this.rasporedSodrziCasRepository.findRasporedInClas(rasporedId,casId);
        if(casExistInRaspored != null){
            throw new IllegalArgumentException("Casot vekje postoi vo rasporedot, ne moze da se dodade potvtorno");
        }
        this.rasporedSodrziCasRepository.dodadiCasVoRaspored(rasporedId,casId);

    }


}
