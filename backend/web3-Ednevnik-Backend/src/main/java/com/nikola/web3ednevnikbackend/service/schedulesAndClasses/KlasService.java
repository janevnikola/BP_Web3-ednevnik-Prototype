package com.nikola.web3ednevnikbackend.service.schedulesAndClasses;

import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieResponseDTO;
import com.nikola.web3ednevnikbackend.dto.classes.KlasRequestDTO;
import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedSoCasoviResponseDTO;
import com.nikola.web3ednevnikbackend.dto.subjects.PredmetResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.UcenikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanSoAktivnostiResponseDTO;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

public interface KlasService {
    List<KlasResponseDTO> getAllKlasovi();
    KlasResponseDTO createKlas(KlasRequestDTO klasRequestDTO);
    KlasResponseDTO getKlasById(UUID id);

    void deleteKlasAndKeepHisData(UUID id);

    List<UcenikResponseDTO> getAllStudentsWhoAreInTheSameClass(UUID classId);

    KlasResponseDTO findKlasByRakovoditel(UUID teacherId);
    void addKlasenRakovoditelToAClass(UUID classId, @NotNull(message = "KlasenRakovoditel id is required") UUID klasenRakovoditelId);

    KlasenRakovoditelResponseDTO getKlasenRakovoditelByKlas(UUID classId);

    RasporedSoCasoviResponseDTO getRasporedZaKlas(UUID classId);

    List<SoopstenieResponseDTO> getSoopstenijaForKlasId(UUID classId);

    NedelenPlanSoAktivnostiResponseDTO getNedelenPlanSoAktivnostiZaKlasot(UUID classId);

    void assignRasporedToKlas(@NotNull UUID klasId, UUID rasporedId);

    List<PredmetResponseDTO> getPredmetiKoiGiSlusaKlasot(UUID classId);

    void addStudentToClass(UUID classId, @NotNull(message = "Student id is required") UUID ucenikId);

    void addPredmetToKLas(UUID classId, UUID predmetId);

    void changeRasporedForClass(UUID classId, UUID rasporedId);
}
