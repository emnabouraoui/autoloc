package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationRequestDTO;
import tn.esprit.autoloc.web.dto.ReservationResponseDTO;

@Mapper(config = MapStructConfig.class, uses = StringTrimmer.class)
public interface ReservationMapper {

    @Mapping(target = "clientId", source = "client.idClient")
    @Mapping(target = "clientNom", source = "client.nom")
    @Mapping(target = "clientPrenom", source = "client.prenom")
    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    @Mapping(target = "immatriculation", source = "vehicule.immatriculation")
    @Mapping(target = "marque", source = "vehicule.marque")
    @Mapping(target = "modele", source = "vehicule.modele")
    @Mapping(target = "contratId", source = "contrat.idContrat")
    ReservationResponseDTO toResponse(Reservation reservation);

    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Reservation toEntity(ReservationRequestDTO dto);

    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    void updateEntity(ReservationRequestDTO dto, @MappingTarget Reservation reservation);
}
