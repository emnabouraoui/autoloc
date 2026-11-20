package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeRequestDTO;
import tn.esprit.autoloc.web.dto.EmployeResponseDTO;

@Mapper(config = MapStructConfig.class, uses = StringTrimmer.class)
public interface EmployeMapper {

    @Mapping(target = "agenceId", source = "agence.idAgence")
    @Mapping(target = "agenceNom", source = "agence.nom")
    EmployeResponseDTO toResponse(Employe employe);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeRequestDTO dto);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    void updateEntity(EmployeRequestDTO dto, @MappingTarget Employe employe);
}
