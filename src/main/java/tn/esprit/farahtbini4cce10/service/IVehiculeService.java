package tn.esprit.farahtbini4cce10.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.farahtbini4cce10.domain.CategorieVehicule;
import tn.esprit.farahtbini4cce10.domain.StatutVehicule;
import tn.esprit.farahtbini4cce10.domain.Vehicule;
import tn.esprit.farahtbini4cce10.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.farahtbini4cce10.web.dto.VehiculeRequestDTO;
import tn.esprit.farahtbini4cce10.web.dto.VehiculeResponseDTO;
import tn.esprit.farahtbini4cce10.web.dto.VehiculeResumeDTO;

public interface IVehiculeService {

    // CRUD avec DTOs
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);

    void deleteById(Long id);

    // Anciennes méthodes (conservées pour compatibilité)
    Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence);

    Vehicule assignAgence(Long idVehicule, Long idAgence);

    Vehicule assignEquipement(Long idVehicule, Long idEquipement);

    void unassignEquipement(Long idVehicule, Long idEquipement);

    // Keyword methods (K1-K10)
    List<VehiculeResumeDTO> findByMarque(String marque);

    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> findByModeleContaining(String motCle);

    List<VehiculeResumeDTO> findByCategorieIn(List<CategorieVehicule> categories);

    boolean existsByImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<VehiculeResumeDTO> findTop3Cheapest();

    List<VehiculeResumeDTO> findByAgence(Long agenceId);

    List<VehiculeResumeDTO> findWithoutAgence();

    // JPQL queries (J1-J8)
    List<VehiculeResumeDTO> findByVilleAgence(String ville);

    List<VehiculeResumeDTO> findByEquipement(String libelle);

    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> findReservesParClient(Long clientId);

    List<VehiculeResumeDTO> findJamaisReserves();

    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDTO> compterParAgence();
}