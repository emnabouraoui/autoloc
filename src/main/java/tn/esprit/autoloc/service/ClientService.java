package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.web.dto.ClientRequestDTO;
import tn.esprit.autoloc.web.dto.ClientResponseDTO;
import tn.esprit.autoloc.web.exception.ConflictException;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import tn.esprit.autoloc.web.mapper.ClientMapper;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientService(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    public List<ClientResponseDTO> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    public ClientResponseDTO findById(Long id) {
        return clientMapper.toResponse(getEntity(id));
    }

    @Transactional
    public ClientResponseDTO create(ClientRequestDTO dto) {
        validateUniqueness(dto, null);
        Client client = clientMapper.toEntity(dto);
        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Transactional
    public ClientResponseDTO update(Long id, ClientRequestDTO dto) {
        Client client = getEntity(id);
        validateUniqueness(dto, client);
        clientMapper.updateEntity(dto, client);
        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Transactional
    public void delete(Long id) {
        clientRepository.delete(getEntity(id));
    }

    private Client getEntity(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    private void validateUniqueness(ClientRequestDTO dto, Client current) {
        String email = dto.email().trim();
        if ((current == null || !current.getEmail().equalsIgnoreCase(email))
                && clientRepository.existsByEmailIgnoreCase(email)) {
            throw new ConflictException("Un client avec cet email existe déjà");
        }

        String numPermis = dto.numPermis().trim();
        if ((current == null || !current.getNumPermis().equalsIgnoreCase(numPermis))
                && clientRepository.existsByNumPermisIgnoreCase(numPermis)) {
            throw new ConflictException("Un client avec ce numéro de permis existe déjà");
        }
    }
}
