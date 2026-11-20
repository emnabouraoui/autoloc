package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

public record ReservationResponseDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long clientId,
        String clientNom,
        String clientPrenom,
        Long vehiculeId,
        String immatriculation,
        String marque,
        String modele,
        Long contratId
) {
}
