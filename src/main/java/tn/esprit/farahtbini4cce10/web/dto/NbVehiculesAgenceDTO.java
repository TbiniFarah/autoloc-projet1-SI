package tn.esprit.farahtbini4cce10.web.dto;

/**
 * DTO pour la requête J8 : nombre de véhicules par agence.
 */
public record NbVehiculesAgenceDTO(
        String agenceNom,
        Long nbVehicules
) {}
