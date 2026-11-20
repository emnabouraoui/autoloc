package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;
import tn.esprit.autoloc.web.dto.EmployeRequestDTO;
import tn.esprit.autoloc.web.dto.EmployeResponseDTO;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    public EmployeService(EmployeRepository employeRepository,
                          AgenceRepository agenceRepository,
                          EmployeMapper employeMapper) {
        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
        this.employeMapper = employeMapper;
    }

    public List<EmployeResponseDTO> findAll() {
        return employeRepository.findAll().stream()
                .map(employeMapper::toResponse)
                .toList();
    }

    public EmployeResponseDTO findById(Long id) {
        return employeMapper.toResponse(getEntity(id));
    }

    @Transactional
    public EmployeResponseDTO create(EmployeRequestDTO dto) {
        Employe employe = employeMapper.toEntity(dto);
        employe.setAgence(getAgence(dto.agenceId()));
        return employeMapper.toResponse(employeRepository.save(employe));
    }

    @Transactional
    public EmployeResponseDTO update(Long id, EmployeRequestDTO dto) {
        Employe employe = getEntity(id);
        employeMapper.updateEntity(dto, employe);
        employe.setAgence(getAgence(dto.agenceId()));
        return employeMapper.toResponse(employeRepository.save(employe));
    }

    @Transactional
    public void delete(Long id) {
        employeRepository.delete(getEntity(id));
    }

    /**
     * Affecte un employé à une agence.
     * Un employé ne peut appartenir qu'à une seule agence : l'affectation
     * remplace donc l'agence précédente.
     */
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = getEntity(idEmploye);
        Agence agence = getAgence(idAgence);
        employe.setAgence(agence);
        return employeRepository.save(employe);
    }

    /**
     * Désaffecte un employé de son agence sans supprimer l'employé.
     */
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = getEntity(idEmploye);
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    private Employe getEntity(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }

    private Agence getAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }
}
