package tn.esprit.farahtbini4cce10.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.farahtbini4cce10.domain.CategorieVehicule;
import tn.esprit.farahtbini4cce10.domain.StatutVehicule;
import tn.esprit.farahtbini4cce10.domain.Vehicule;
import tn.esprit.farahtbini4cce10.service.IVehiculeService;
import tn.esprit.farahtbini4cce10.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.farahtbini4cce10.web.dto.VehiculeRequestDTO;
import tn.esprit.farahtbini4cce10.web.dto.VehiculeResponseDTO;
import tn.esprit.farahtbini4cce10.web.dto.VehiculeResumeDTO;

@Tag(name = "Véhicules", description = "Gestion des véhicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    // ========== CRUD AVEC DTOs ==========

    @Operation(summary = "Lister les véhicules (format résumé)")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Consulter un véhicule (détails complets)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Consultation réussie"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")})
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@Parameter(description = "Identifiant (véhicule)") @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Création réussie"),
            @ApiResponse(responseCode = "400", description = "Données invalides")})
    @PostMapping
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            value = """
                                    {
                                      "immatriculation": "120TU1001",
                                      "marque": "Peugeot",
                                      "modele": "308",
                                      "categorie": "BERLINE",
                                      "tarifJournalier": 85.00,
                                      "agenceId": 1
                                    }
                                    """
                    )
            )
    )
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        VehiculeResponseDTO created = vehiculeService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Modification réussie"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")})
    @PutMapping("/{id}")
    public ResponseEntity<VehiculeResponseDTO> update(
            @Parameter(description = "Identifiant (véhicule)") @PathVariable Long id,
            @Valid @RequestBody VehiculeRequestDTO dto) {
        VehiculeResponseDTO updated = vehiculeService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Suppression réussie"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")})
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant (véhicule)") @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    // ========== ANCIENNES MÉTHODES (compatibilité) ==========

    @Operation(summary = "Ajouter un véhicule avec ses équipements (cascade) et l'affecter à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Création et affectation réussies"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")})
    @PostMapping("/agence/{idAgence}")
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule addAndAssignAgence(@RequestBody Vehicule vehicule,
                                       @Parameter(description = "Identifiant (agence)") @PathVariable Long idAgence) {
        return vehiculeService.addAndAssignAgence(vehicule, idAgence);
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Affectation réussie"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")})
    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule assignAgence(@Parameter(description = "Identifiant (véhicule)") @PathVariable Long idVehicule,
                                 @Parameter(description = "Identifiant (agence)") @PathVariable Long idAgence) {
        return vehiculeService.assignAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Affectation réussie"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")})
    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule assignEquipement(@Parameter(description = "Identifiant (véhicule)") @PathVariable Long idVehicule,
                                     @Parameter(description = "Identifiant (équipement)") @PathVariable Long idEquipement) {
        return vehiculeService.assignEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Retrait réussi"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")})
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unassignEquipement(@Parameter(description = "Identifiant (véhicule)") @PathVariable Long idVehicule,
                                   @Parameter(description = "Identifiant (équipement)") @PathVariable Long idEquipement) {
        vehiculeService.unassignEquipement(idVehicule, idEquipement);
    }

    // ========== KEYWORD METHODS (K1-K10) ==========

    @Operation(summary = "K1 - Rechercher par marque")
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @Operation(summary = "K2 - Rechercher par catégorie et statut")
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "K3 - Rechercher par tarif entre min et max (triés par tarif croissant)")
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifBetween(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifBetween(min, max);
    }

    @Operation(summary = "K4 - Rechercher par modèle contenant un mot-clé")
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContaining(@PathVariable String motCle) {
        return vehiculeService.findByModeleContaining(motCle);
    }

    @Operation(summary = "K5 - Rechercher par liste de catégories")
    @PostMapping("/recherche/categories")
    public List<VehiculeResumeDTO> findByCategorieIn(@RequestBody List<CategorieVehicule> categories) {
        return vehiculeService.findByCategorieIn(categories);
    }

    @Operation(summary = "K6 - Vérifier si une immatriculation existe")
    @GetMapping("/recherche/exists/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @Operation(summary = "K7 - Compter véhicules par statut")
    @GetMapping("/recherche/count/statut/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @Operation(summary = "K8 - Les 3 véhicules les moins chers")
    @GetMapping("/recherche/top3-cheapest")
    public List<VehiculeResumeDTO> findTop3Cheapest() {
        return vehiculeService.findTop3Cheapest();
    }

    @Operation(summary = "K9 - Véhicules d'une agence")
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @Operation(summary = "K10 - Véhicules sans agence")
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findWithoutAgence() {
        return vehiculeService.findWithoutAgence();
    }

    // ========== JPQL QUERIES (J1-J8) ==========

    @Operation(summary = "J1 - Véhicules des agences d'une ville")
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @Operation(summary = "J2 - Véhicules possédant un équipement donné")
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @Operation(summary = "J3 - Véhicules possédant au moins N équipements")
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "J4 - Véhicules déjà réservés par un client")
    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @Operation(summary = "J5 - Véhicules jamais réservés")
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    @Operation(summary = "J6 - Véhicules en maintenance à une date")
    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @Operation(summary = "J8 - Nombre de véhicules par agence")
    @GetMapping("/stats/par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeService.compterParAgence();
    }
}