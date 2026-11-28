package tn.esprit.farahtbini4cce10.web.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import tn.esprit.farahtbini4cce10.domain.CategorieVehicule;

/**
 * DTO de requête : données saisies par l'utilisateur pour créer ou modifier un véhicule.
 * Pas d'id ni de statut (assignés par le système).
 */
public record VehiculeRequestDTO(
        @NotBlank(message = "L'immatriculation est obligatoire")
        @Pattern(regexp = "\\d{3}TU\\d{4}", message = "Format attendu : 120TU1001")
        String immatriculation,

        @NotBlank(message = "La marque est obligatoire")
        @Size(max = 30, message = "La marque ne peut dépasser 30 caractères")
        String marque,

        @NotBlank(message = "Le modèle est obligatoire")
        @Size(max = 30, message = "Le modèle ne peut dépasser 30 caractères")
        String modele,

        @NotNull(message = "La catégorie est obligatoire")
        CategorieVehicule categorie,

        @NotNull(message = "Le tarif journalier est obligatoire")
        @Positive(message = "Le tarif journalier doit être strictement positif")
        BigDecimal tarifJournalier,

        @NotNull(message = "L'agence est obligatoire")
        Long agenceId
) {}
