package tn.esprit.farahtbini4cce10.web.dto;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.farahtbini4cce10.domain.CategorieVehicule;
import tn.esprit.farahtbini4cce10.domain.StatutVehicule;

/**
 * DTO de réponse détaillé : expose tous les attributs du véhicule,
 * le nom de l'agence et les libellés des équipements.
 * L'id et le statut sont présents car ils sont calculés/assignés par le système.
 */
public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String agenceNom,
        List<String> equipements
) {}
