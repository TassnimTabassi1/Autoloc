package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.mapper.ClientMapper;
import tn.esprit.autolocapi.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public List<Client> getAllClient() {
        return clientRepository.findAll();
    }

    @Override
    public void supprimerClientById(Long id) {
        clientRepository.deleteById(id);
    }

    // ===== Activité DTO =====

    // Ajout : RequestDto -> Client -> save -> ResponseDto
    @Override
    public ClientResponseDto ajouterClientDto(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);
        client.setDateInscription(LocalDate.now()); // pas dans le DTO, rempli automatiquement
        Client saved = clientRepository.save(client);
        return clientMapper.toResponseDto(saved);
    }

    // Consultation : Client -> ResponseDto
    @Override
    public ClientResponseDto getClientDtoById(Long id) {
        Client client = clientRepository.findById(id).orElse(null);
        return clientMapper.toResponseDto(client);
    }
}
