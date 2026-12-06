package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import tn.esprit.autolocapi.domain.Vehicule;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    // 1. Véhicules d'une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // 3. Nombre de véhicules de chaque agence
    @Query("SELECT a.idAgence, a.ville, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.ville")
    List<Object[]> countVehiculesByAgence();
}
