package tn.esprit.autolocapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;

// MapStruct génère automatiquement l'implémentation de cette interface
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ClientMapper {

    // ClientRequestDto -> Client (pour l'ajout)
    Client toEntity(ClientRequestDto dto);

    // Client -> ClientResponseDto (pour la consultation)
    ClientResponseDto toResponseDto(Client client);
}
