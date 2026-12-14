package tn.esprit.autolocapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.service.IReservationService;
import java.util.List;

// ===== Activité DTO : consultation des réservations =====
@RestController
@RequestMapping("/api/reservations")
@AllArgsConstructor
public class ReservationDtoController {
    private final IReservationService reservationService;

    // GET /api/reservations : toutes les réservations (DTO)
    @GetMapping
    public List<ReservationResponseDto> getAll() {
        return reservationService.getAllReservationsDto();
    }

    // GET /api/reservations/client/{idClient} : réservations d'un client (DTO)
    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsDtoByClient(idClient);
    }
}
