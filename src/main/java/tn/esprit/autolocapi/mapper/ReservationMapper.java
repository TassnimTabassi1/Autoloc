package tn.esprit.autolocapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;

import java.util.List;

// MapStruct génère automatiquement l'implémentation de cette interface
@Mapper(componentModel = "spring")
public interface ReservationMapper {

    // Reservation -> ReservationResponseDto (on utilise les relations client et vehicule)
    @Mapping(source = "client.nom", target = "nomClient")
    @Mapping(source = "client.prenom", target = "prenomClient")
    @Mapping(source = "vehicule.marque", target = "marque")
    @Mapping(source = "vehicule.modele", target = "modele")
    @Mapping(source = "vehicule.immatriculation", target = "immatriculation")
    ReservationResponseDto toResponseDto(Reservation reservation);

    // Liste de réservations -> liste de DTO
    List<ReservationResponseDto> toResponseDtoList(List<Reservation> reservations);
}
