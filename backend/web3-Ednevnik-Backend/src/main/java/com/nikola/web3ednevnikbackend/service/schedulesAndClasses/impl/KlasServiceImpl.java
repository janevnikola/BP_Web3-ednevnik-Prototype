package com.nikola.web3ednevnikbackend.service.schedulesAndClasses.impl;

import com.nikola.web3ednevnikbackend.config.security.CustomUserDetails;
import com.nikola.web3ednevnikbackend.dto.annoucements.SoopstenieResponseDTO;
import com.nikola.web3ednevnikbackend.dto.classes.KlasRequestDTO;
import com.nikola.web3ednevnikbackend.dto.classes.KlasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.CasResponseDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedResponseDTO;
import com.nikola.web3ednevnikbackend.dto.schedules.RasporedSoCasoviResponseDTO;
import com.nikola.web3ednevnikbackend.dto.subjects.PredmetResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.KlasenRakovoditelResponseDTO;
import com.nikola.web3ednevnikbackend.dto.users.UcenikResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.AktivnostZaNedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanResponseDTO;
import com.nikola.web3ednevnikbackend.dto.weeklyplans.NedelenPlanSoAktivnostiResponseDTO;
import com.nikola.web3ednevnikbackend.repository.annoucements.SoopstenieRepository;
import com.nikola.web3ednevnikbackend.repository.schedulesAndClassesRepositories.RasporedSodrzi_CasRepository;
import com.nikola.web3ednevnikbackend.repository.subjectsAndTeachersRepository.KlasSlusa_PredmetRepository;
import com.nikola.web3ednevnikbackend.repository.subjectsAndTeachersRepository.PredmetRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.KlasRepository;
import com.nikola.web3ednevnikbackend.repository.usersRepository.UcenikRepository;
import com.nikola.web3ednevnikbackend.repository.weeklyPlansAndActivitiesRepository.NedelenPlanRepository;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.KlasService;
import com.nikola.web3ednevnikbackend.service.schedulesAndClasses.RasporedService;
import com.nikola.web3ednevnikbackend.service.subjects.PredmetService;
import com.nikola.web3ednevnikbackend.service.users.Klasen_RakovoditelService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

@Service
public class KlasServiceImpl implements KlasService {
    private final KlasRepository klasRepository;
    private final Klasen_RakovoditelService klasenRakovoditelService;
    private final RasporedService rasporedService;
    private final UcenikRepository ucenikRepository;
    private final RasporedSodrzi_CasRepository rasporedSodrziCasRepository;
    private final SoopstenieRepository soopstenieRepository;
    private final NedelenPlanRepository nedelenPlanRepository;
    private final PredmetService predmetService;
    private final KlasSlusa_PredmetRepository klasSlusaPredmetRepository;


    public KlasServiceImpl(KlasRepository klasRepository, Klasen_RakovoditelService klasenRakovoditelService, RasporedService rasporedService, UcenikRepository ucenikRepository, RasporedSodrzi_CasRepository rasporedSodrziCasRepository, SoopstenieRepository soopstenieRepository, NedelenPlanRepository nedelenPlanRepository, PredmetService predmetService, KlasSlusa_PredmetRepository klasSlusaPredmetRepository) {
        this.klasRepository = klasRepository;
        this.klasenRakovoditelService = klasenRakovoditelService;
        this.rasporedService = rasporedService;
        this.ucenikRepository = ucenikRepository;

        this.rasporedSodrziCasRepository = rasporedSodrziCasRepository;
        this.soopstenieRepository = soopstenieRepository;
        this.nedelenPlanRepository = nedelenPlanRepository;
        this.predmetService = predmetService;
        this.klasSlusaPredmetRepository = klasSlusaPredmetRepository;
    }

    @Override
    public List<KlasResponseDTO> getAllKlasovi() {
        return this.klasRepository.findAllKlasovi();
    }

    @Override
    public KlasResponseDTO createKlas(KlasRequestDTO klasRequestDTO) {


        klasenRakovoditelService.findKlasen_RakovoditelById(klasRequestDTO.getKlasenRakovoditelId());
        this.klasRepository.findKlasId(
                klasRequestDTO.getGodinaNaSlusanje(),
                klasRequestDTO.getParalelka(),
                klasRequestDTO.getOddelenie(),
                klasRequestDTO.getKlasenRakovoditelId()
        );
        this.klasRepository.createKlas(klasRequestDTO.getGodinaNaSlusanje(), klasRequestDTO.getParalelka(), klasRequestDTO.getOddelenie(), true, klasRequestDTO.getKlasenRakovoditelId());

        UUID klasId = this.klasRepository.findKlasId(
                klasRequestDTO.getGodinaNaSlusanje(),
                klasRequestDTO.getParalelka(),
                klasRequestDTO.getOddelenie(),
                klasRequestDTO.getKlasenRakovoditelId()
        );
        KlasResponseDTO klasResponseDTO = this.klasRepository.findKlasById(klasId);
        return klasResponseDTO;
    }

    @Override
    public KlasResponseDTO getKlasById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("Invalid klas id");
        }
        return this.klasRepository.findKlasById(id);
    }

    @Override
    public void deleteKlasAndKeepHisData(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("Invalid klas id");
        }
        this.klasRepository.deleteKlasButKeepHisRecord(id);
    }

    @Override
    public List<UcenikResponseDTO> getAllStudentsWhoAreInTheSameClass(UUID classId) {
        if (classId == null) {
            throw new IllegalArgumentException("Class id cannot be null");
        }
        KlasResponseDTO klasResponseDTO = klasRepository.findKlasById(classId);
        UUID klasId = klasResponseDTO.getId();
        if (klasId == null) {
            throw new IllegalArgumentException("klas with that id not found");
        }
        return ucenikRepository.findAllStudentsByClassId(klasId);
    }

    @Override
    public KlasResponseDTO findKlasByRakovoditel(UUID teacherId) {
        return klasRepository.findByKlasenRakovoditelId(teacherId);
    }

    @Override
    public void addKlasenRakovoditelToAClass(UUID classId, UUID klasenRakovoditelId) {
        if (classId == null || klasenRakovoditelId == null) {
            throw new IllegalArgumentException("Class id  and klasenRakovoditel id is required");
        }
        KlasResponseDTO klas = klasRepository.findKlasById(classId);


        if (!klas.getActive()) {
            throw new IllegalStateException("Class not found or inactive");
        }

        KlasenRakovoditelResponseDTO klasenRakovoditelResponseDTO = this.klasenRakovoditelService.findKlasen_RakovoditelById(klasenRakovoditelId);

        if (klasenRakovoditelResponseDTO == null) {
            throw new IllegalArgumentException("Klasen Rakovoditel not found");

        }

        if (klas.getKlasenRakovoditelId() != null &&
                klas.getKlasenRakovoditelId().equals(classId)) {

            throw new IllegalStateException("Klasen Rakovoditel is already rakovodi this class");
        }

        this.klasRepository.updateKlasenRakovoditel(klasenRakovoditelId, classId);
    }

    @Override
    public KlasenRakovoditelResponseDTO getKlasenRakovoditelByKlas(UUID classId) {
        if (classId == null) {
            throw new IllegalArgumentException("Class id cannot be null");
        }
        KlasResponseDTO klas = klasRepository.findKlasById(classId);

        if (klas == null) {
            throw new IllegalArgumentException("Class not found");
        }


        if (!klas.getActive()) {
            throw new IllegalStateException("Class not found or inactive");
        }

        UUID klasenRakovoditelId = klas.getKlasenRakovoditelId();
        if (klasenRakovoditelId == null) {
            throw new IllegalStateException("Class does not have assigned class teacher");
        }


        KlasenRakovoditelResponseDTO klasenRakovoditelResponseDTO =
                this.klasenRakovoditelService.findKlasen_RakovoditelById(klasenRakovoditelId);

        if (klasenRakovoditelResponseDTO == null) {
            throw new IllegalStateException("Class teacher not found");
        }

        return klasenRakovoditelResponseDTO;
    }


    @Override
    public NedelenPlanSoAktivnostiResponseDTO getNedelenPlanSoAktivnostiZaKlasot(UUID classId) {
        if (classId == null) {
            throw new IllegalArgumentException("Class id cannot be null");
        }

        KlasResponseDTO klas = klasRepository.findKlasById(classId);

        if (klas == null) {
            throw new IllegalArgumentException("Class not found");
        }

        if (!klas.getActive()) {
            throw new IllegalStateException("Class is inactive");
        }
        NedelenPlanResponseDTO nedelenPlanResponseDTO = this.nedelenPlanRepository.findNedelenPlanBySledenOdKlas(classId);
        if (nedelenPlanResponseDTO == null) {
            throw new IllegalStateException("No weekly plan assigned to class");
        }
        List<AktivnostZaNedelenPlanResponseDTO> aktivnosti =
                nedelenPlanRepository.findAktivnostiByNedelenPlanId(
                        nedelenPlanResponseDTO.getId());
        Map<String, List<AktivnostZaNedelenPlanResponseDTO>> grouped =
                aktivnosti.stream()
                        .sorted(Comparator.comparing(AktivnostZaNedelenPlanResponseDTO::getDenVo_Nedelata))
                        .collect(Collectors.groupingBy(
                                AktivnostZaNedelenPlanResponseDTO::getDenVo_Nedelata,
                                LinkedHashMap::new,
                                Collectors.toList()
                        ));
        return new NedelenPlanSoAktivnostiResponseDTO(
                nedelenPlanResponseDTO.getId(),
                nedelenPlanResponseDTO.getSledenOdKlasId(),
                nedelenPlanResponseDTO.getDatumOd(),
                nedelenPlanResponseDTO.getDatumDo(),
                nedelenPlanResponseDTO.getActive(),
                grouped
        );
    }

    @Override
    public void assignRasporedToKlas(UUID klasId, UUID rasporedId) {
        KlasResponseDTO klasResponseDTO = klasRepository.findKlasById(klasId);
        RasporedResponseDTO rasporedResponseDTO = this.rasporedService.getRasporedById(rasporedId);
        if (klasResponseDTO.getKoristiRasporedId() != null) {
            throw new IllegalStateException("Class already has a raspored");
        }
        if (klasResponseDTO == null) {
            throw new IllegalArgumentException("Class not found");
        }
        if (rasporedResponseDTO == null) {
            throw new IllegalArgumentException("Raspored not found");
        }
        this.klasRepository.updateRasporedZaKlas(klasId, rasporedId);
    }

    @Override
    public List<PredmetResponseDTO> getPredmetiKoiGiSlusaKlasot(UUID classId) {
        KlasResponseDTO klasResponseDTO = klasRepository.findKlasById(classId);
        if (klasResponseDTO == null) {
            throw new IllegalArgumentException("Class not found");
        }
        if (!klasResponseDTO.getActive()) {
            throw new IllegalStateException("Class is inactive");
        }
        List<PredmetResponseDTO> predmetiZaKlas = this.predmetService.getAllPredmetiZaKlas(classId);
        return predmetiZaKlas;
    }

    @Override
    public void addStudentToClass(UUID classId, UUID ucenikId) {
        if (classId == null) {
            throw new IllegalArgumentException("Class id cannot be null");
        }
        //check if the student has a class
        UcenikResponseDTO ucenikResponseDTO = ucenikRepository.findUcenikById(ucenikId);
        if (ucenikResponseDTO.getClass() != null) {
            throw new IllegalStateException("The student already has a class");
        }
        this.ucenikRepository.updateStudentClass(ucenikId, classId);

    }

    @Override
    public void addPredmetToKLas(UUID classId, UUID predmetId) {
        if (classId == null) {
            throw new IllegalArgumentException("Class id cannot be null");
        }
        if (predmetId == null) {
            throw new IllegalArgumentException("Predmet id cannot be null");
        }
        this.klasSlusaPredmetRepository.dodadiPredmetZaSlusanjeZaKlas(classId, predmetId);

    }

    @Override
    public void changeRasporedForClass(UUID classId, UUID rasporedId) {
        if (classId == null) {
            throw new IllegalArgumentException("Class id cannot be null");
        }
        if (rasporedId == null) {
            throw new IllegalArgumentException("Raspored id cannot be null");
        }
        RasporedResponseDTO rasporedResponseDTO = this.rasporedService.getRasporedById(rasporedId);
        if (rasporedResponseDTO == null) {
            throw new IllegalArgumentException("class not found");
        }
        this.klasRepository.updateRasporedZaKlas(classId, rasporedId);
    }

    private void validateParentAccess(UUID classId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails user = (CustomUserDetails) auth.getPrincipal();
        boolean isRoditel = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_RODITEL"));
        if (isRoditel) {
            List<UcenikResponseDTO> ucenici = this.ucenikRepository.getUcenikByParentId(user.getId());

            boolean hasAccessToClass = ucenici.stream()
                    .anyMatch(u -> u.getUciVoKlasId() != null && u.getUciVoKlasId().equals(classId));

            if (!hasAccessToClass) {
                throw new AccessDeniedException("Access denied");
            }
        }
    }

    @Override
    public RasporedSoCasoviResponseDTO getRasporedZaKlas(UUID classId) {

        if (classId == null) {
            throw new IllegalArgumentException("Class id cannot be null");
        }
        this.validateParentAccess(classId);

        KlasResponseDTO klas = klasRepository.findKlasById(classId);

        if (klas == null) {
            throw new IllegalArgumentException("Class not found");
        }

        if (!klas.getActive()) {
            throw new IllegalStateException("Class is inactive");
        }

        if (klas.getKoristiRasporedId() == null) {
            return null;
        }

        UUID rasporedId = klas.getKoristiRasporedId();

        RasporedResponseDTO raspored =
                rasporedService.getRasporedById(rasporedId);

        if (!raspored.getActive()) {
            throw new IllegalStateException("Raspored is inactive");
        }

        List<CasResponseDTO> casovi =
                rasporedSodrziCasRepository
                        .najdiGiSiteCasoviZaDadenRasporedId(rasporedId);

        //soritranje po den i casovi
        List<CasResponseDTO> sorted =
                casovi.stream()
                        .sorted(
                                Comparator
                                        .comparing(CasResponseDTO::getDenVo_Nedelata)
                                        .thenComparing(CasResponseDTO::getReden_cas)
                        )
                        .toList();
        Map<String, List<CasResponseDTO>> grouped =
                sorted.stream()
                        .collect(Collectors.groupingBy(
                                CasResponseDTO::getDenVo_Nedelata,
                                LinkedHashMap::new,
                                Collectors.toList()
                        ));

        return new RasporedSoCasoviResponseDTO(
                raspored.getId(),
                raspored.getNaslov(),
                raspored.getTipRaspored(),
                grouped
        );
    }

    @Override
    public List<SoopstenieResponseDTO> getSoopstenijaForKlasId(UUID classId) {
        if (classId == null) {
            throw new IllegalArgumentException("Class id cannot be null");
        }

        KlasResponseDTO klas = klasRepository.findKlasById(classId);

        if (klas == null) {
            throw new IllegalArgumentException("Class not found");
        }

        if (!klas.getActive()) {
            throw new IllegalStateException("Class is inactive");
        }

        return soopstenieRepository.findAllByKlasId(classId);
    }


}



