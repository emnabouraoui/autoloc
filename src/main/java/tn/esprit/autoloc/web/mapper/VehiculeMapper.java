package tn.esprit.autoloc.web.mapper;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.EquipementResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;

import java.util.Comparator;

@Mapper(config = MapStructConfig.class, uses = {EquipementMapper.class, StringTrimmer.class})
public interface VehiculeMapper {

    @Mapping(target = "agenceId", source = "agence.idAgence")
    @Mapping(target = "agenceNom", source = "agence.nom")
    VehiculeResponseDTO toResponse(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    void updateEntity(VehiculeRequestDTO dto, @MappingTarget Vehicule vehicule);

    @AfterMapping
    default void trierEquipements(@MappingTarget VehiculeResponseDTO response) {
        if (response.equipements() != null) {
            response.equipements().sort(Comparator.comparing(EquipementResponseDTO::idEquipement));
        }
    }
}
