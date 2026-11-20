package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.web.dto.EquipementRequestDTO;
import tn.esprit.autoloc.web.dto.EquipementResponseDTO;
import tn.esprit.autoloc.web.exception.ConflictException;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import tn.esprit.autoloc.web.mapper.EquipementMapper;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EquipementService {

    private final EquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    public EquipementService(EquipementRepository equipementRepository,
                             EquipementMapper equipementMapper) {
        this.equipementRepository = equipementRepository;
        this.equipementMapper = equipementMapper;
    }

    public List<EquipementResponseDTO> findAll() {
        return equipementRepository.findAll().stream()
                .map(equipementMapper::toResponse)
                .toList();
    }

    public EquipementResponseDTO findById(Long id) {
        return equipementMapper.toResponse(getEntity(id));
    }

    @Transactional
    public EquipementResponseDTO create(EquipementRequestDTO dto) {
        String libelle = dto.libelle().trim();
        if (equipementRepository.existsByLibelleIgnoreCase(libelle)) {
            throw new ConflictException("Un équipement avec ce libellé existe déjà");
        }

        Equipement equipement = equipementMapper.toEntity(dto);
        return equipementMapper.toResponse(equipementRepository.save(equipement));
    }

    @Transactional
    public EquipementResponseDTO update(Long id, EquipementRequestDTO dto) {
        Equipement equipement = getEntity(id);
        String libelle = dto.libelle().trim();
        if (!equipement.getLibelle().equalsIgnoreCase(libelle)
                && equipementRepository.existsByLibelleIgnoreCase(libelle)) {
            throw new ConflictException("Un équipement avec ce libellé existe déjà");
        }

        equipementMapper.updateEntity(dto, equipement);
        return equipementMapper.toResponse(equipementRepository.save(equipement));
    }

    @Transactional
    public void delete(Long id) {
        equipementRepository.delete(getEntity(id));
    }

    private Equipement getEntity(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }
}
