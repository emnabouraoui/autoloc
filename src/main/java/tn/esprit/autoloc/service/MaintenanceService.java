package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.web.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.web.dto.MaintenanceResponseDTO;
import tn.esprit.autoloc.web.exception.BusinessRuleException;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import tn.esprit.autoloc.web.mapper.MaintenanceMapper;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final MaintenanceMapper maintenanceMapper;

    public MaintenanceService(MaintenanceRepository maintenanceRepository,
                              VehiculeRepository vehiculeRepository,
                              MaintenanceMapper maintenanceMapper) {
        this.maintenanceRepository = maintenanceRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.maintenanceMapper = maintenanceMapper;
    }

    public List<MaintenanceResponseDTO> findAll() {
        return maintenanceRepository.findAll().stream()
                .map(maintenanceMapper::toResponse)
                .toList();
    }

    public MaintenanceResponseDTO findById(Long id) {
        return maintenanceMapper.toResponse(getEntity(id));
    }

    @Transactional
    public MaintenanceResponseDTO create(MaintenanceRequestDTO dto) {
        validateDates(dto);
        Vehicule vehicule = getVehicule(dto.vehiculeId());
        Maintenance maintenance = maintenanceMapper.toEntity(dto);
        maintenance.setVehicule(vehicule);
        return maintenanceMapper.toResponse(maintenanceRepository.save(maintenance));
    }

    @Transactional
    public MaintenanceResponseDTO update(Long id, MaintenanceRequestDTO dto) {
        validateDates(dto);
        Maintenance maintenance = getEntity(id);
        Vehicule vehicule = getVehicule(dto.vehiculeId());
        maintenanceMapper.updateEntity(dto, maintenance);
        maintenance.setVehicule(vehicule);
        return maintenanceMapper.toResponse(maintenanceRepository.save(maintenance));
    }

    @Transactional
    public void delete(Long id) {
        maintenanceRepository.delete(getEntity(id));
    }

    private Maintenance getEntity(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
    }

    private Vehicule getVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    private void validateDates(MaintenanceRequestDTO dto) {
        if (dto.dateFin() != null && dto.dateFin().isBefore(dto.dateDebut())) {
            throw new BusinessRuleException("La date de fin doit être postérieure ou égale à la date de début");
        }
    }
}
