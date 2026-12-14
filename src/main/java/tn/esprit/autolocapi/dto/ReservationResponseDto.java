package tn.esprit.autolocapi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

// DTO renvoyé par l'API lors de la consultation des réservations
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut;

    // infos du client
    private String nomClient;
    private String prenomClient;

    // infos du véhicule
    private String marque;
    private String modele;
    private String immatriculation;
}
