package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.web.dto.AgenceRequestDTO;
import tn.esprit.autoloc.web.dto.AgenceResponseDTO;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import tn.esprit.autoloc.web.mapper.AgenceMapper;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AgenceService {

    private final AgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    public AgenceService(AgenceRepository agenceRepository, AgenceMapper agenceMapper) {
        this.agenceRepository = agenceRepository;
        this.agenceMapper = agenceMapper;
    }

    public List<AgenceResponseDTO> findAll() {
        return agenceRepository.findAll().stream()
                .map(agenceMapper::toResponse)
                .toList();
    }

    public AgenceResponseDTO findById(Long id) {
        return agenceMapper.toResponse(getEntity(id));
    }

    @Transactional
    public AgenceResponseDTO create(AgenceRequestDTO dto) {
        Agence agence = agenceMapper.toEntity(dto);
        return agenceMapper.toResponse(agenceRepository.save(agence));
    }

    @Transactional
    public AgenceResponseDTO update(Long id, AgenceRequestDTO dto) {
        Agence agence = getEntity(id);
        agenceMapper.updateEntity(dto, agence);
        return agenceMapper.toResponse(agenceRepository.save(agence));
    }

    @Transactional
    public void delete(Long id) {
        agenceRepository.delete(getEntity(id));
    }

    private Agence getEntity(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }
}
