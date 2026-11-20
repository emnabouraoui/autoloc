package tn.esprit.autoloc.web.mapper;

import org.mapstruct.MapperConfig;
import org.mapstruct.ReportingPolicy;

/**
 * Configuration commune aux mappers MapStruct de l'application.
 *
 * Les mappers sont exposés comme beans Spring et toute propriété de destination
 * non mappée doit être explicitement ignorée afin d'éviter les régressions.
 */
@MapperConfig(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface MapStructConfig {
}
