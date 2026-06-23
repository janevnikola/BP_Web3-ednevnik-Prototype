package com.nikola.web3ednevnikbackend.service.schedulesAndClasses.impl;

import com.nikola.web3ednevnikbackend.dto.schedules.RasporedRequestDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.DirektorAdminResponseDTO;
import com.nikola.web3ednevnikbackend.repository.schedulesAndClassesRepositories.RasporedRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.KlasRepository;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.RasporedService;
import com.nikola.web3ednevnikbackend.service.users.Direktor_AdminService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class RasporedServiceImpl implements RasporedService {
    private final RasporedRepository rasporedRepository;
    private final Direktor_AdminService direktorAdminService;
  private final KlasRepository klasRepository;

    public RasporedServiceImpl(RasporedRepository rasporedRepository, Direktor_AdminService direktorAdminService, KlasRepository klasRepository) {
        this.rasporedRepository = rasporedRepository;
        this.direktorAdminService = direktorAdminService;
        this.klasRepository = klasRepository;
    }

    @Override
    public List<RasporedResponseDTO> getAllRasporedi() {
        return this.rasporedRepository.findAllRasporedi();
    }

    @Override
    public RasporedResponseDTO getRasporedById(UUID id) {
        return this.rasporedRepository.findRasporedById(id);
    }

    @Override
    public RasporedResponseDTO createRaspored(RasporedRequestDTO rasporedRequestDTO) {
       if(rasporedRequestDTO.getNaslov() == null || rasporedRequestDTO.getNaslov().isEmpty() ||
               rasporedRequestDTO.getTipRaspored() == null || rasporedRequestDTO.getTipRaspored().isEmpty() ||
               rasporedRequestDTO.getIzgotvenOdId() == null
       ){
           throw new  IllegalArgumentException("Invalid raspored data");
       }
        DirektorAdminResponseDTO direktorAdminResponseDTO = direktorAdminService.getDirektorAdminById(rasporedRequestDTO.getIzgotvenOdId());
       this.rasporedRepository.createRaspored(rasporedRequestDTO.getNaslov(),
               rasporedRequestDTO.getTipRaspored(),
               rasporedRequestDTO.getIzgotvenOdId(),
               true
               );
        UUID rasporedId = rasporedRepository.findRasporedByParams(
                rasporedRequestDTO.getNaslov(),
                rasporedRequestDTO.getTipRaspored(),
                rasporedRequestDTO.getIzgotvenOdId()
        );

        if (rasporedRequestDTO.getKlasId() != null) {
            klasRepository.updateRasporedZaKlas(
                    rasporedRequestDTO.getKlasId(),
                    rasporedId
            );
        }
        RasporedResponseDTO rasporedResponseDTO = this.rasporedRepository.findRasporedById(rasporedId);
        return rasporedResponseDTO;
    }

    @Override
    public void deleteRasporedButKeepHisRecords(UUID rasporedId) {
        if(rasporedId == null) {
            throw new  IllegalArgumentException("Invalid raspored Id");
        }
        RasporedResponseDTO rasporedResponseDTO = this.rasporedRepository.findRasporedById(rasporedId);

        this.rasporedRepository.deleteRasporedById(rasporedId);

    }
}
