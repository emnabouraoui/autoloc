package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.web.dto.TarificationRequestDTO;
import tn.esprit.autoloc.web.dto.TarificationResponseDTO;

@Mapper(config = MapStructConfig.class)
public interface TarificationMapper {

    @Mapping(target = "type", source = "request.type")
    @Mapping(target = "tarifJournalier", source = "request.tarifJournalier")
    @Mapping(target = "jours", source = "request.jours")
    @Mapping(target = "montant", source = "montant")
    TarificationResponseDTO toResponse(TarificationRequestDTO request, double montant);
}
