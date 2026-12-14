package tn.esprit.autolocapi.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.service.IClientService;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
public class ClientController {
    private final IClientService clientService;

    // ===== Activité DTO =====

    // POST /api/clients : ajouter un client avec un DTO
    @PostMapping
    public ClientResponseDto ajouter(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.ajouterClientDto(dto);
    }

    // GET /api/clients/{id} : consulter un client avec un DTO
    @GetMapping("/{id}")
    public ClientResponseDto getById(@PathVariable Long id) {
        return clientService.getClientDtoById(id);
    }

    // ===== Méthodes existantes =====

    @PutMapping("/modifier")
    public Client modifier(@RequestBody Client client) {
        return clientService.modifierClient(client);
    }

    @GetMapping("/all")
    public List<Client> getAll() {
        return clientService.getAllClient();
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        clientService.supprimerClientById(id);
    }
}
