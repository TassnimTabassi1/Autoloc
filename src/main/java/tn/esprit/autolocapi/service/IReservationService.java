package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    Reservation getReservationById(Long id);
    List<Reservation> getAllReservation();
    void supprimerReservationById(Long id);

    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();

    // ===== Activité DTO =====
    List<ReservationResponseDto> getAllReservationsDto();
    List<ReservationResponseDto> getReservationsDtoByClient(Long idClient);
}
