package tn.esprit.farahtbini4cce10.web.dto;

/**
 * DTO résumé : pour les listes et résultats de recherche.
 * Ne contient que l'essentiel pour identifier un véhicule.
 */
public record VehiculeResumeDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele
) {}
