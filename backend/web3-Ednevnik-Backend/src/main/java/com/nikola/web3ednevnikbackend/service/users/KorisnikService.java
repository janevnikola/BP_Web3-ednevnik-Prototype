package com.nikola.web3ednevnikbackend.service.users;

import com.nikola.web3ednevnikbackend.dto.users.*;
import java.util.List;
import java.util.UUID;

public interface KorisnikService {
    List<KorisnikResponseDTO> listAllKorisnici();
    KorisnikResponseDTO getKorisnikById(UUID id);
    KorisnikResponseDTO createKorisnik(KorisnikRequestDTO korisnikRequestDTO);
  UUID  findKorisnikByEPosta(String ePosta);
    public void deleteKorisnikButKeepHisRecord(UUID id);

    KorisnikSecurityDTO getKorisnikSecurityDTOByEmail(String ePosta);

    void updateActiveStatus(UUID ucenikId, Boolean newStatus);
}
