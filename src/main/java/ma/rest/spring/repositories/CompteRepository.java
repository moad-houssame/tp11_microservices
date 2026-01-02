package ma.rest.spring.repositories;

import ma.rest.spring.entities.Compte;
import ma.rest.spring.entities.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

/**
 * Repository pour l'entité Compte avec exposition automatique REST
 */
@RepositoryRestResource(collectionResourceRel = "comptes", itemResourceRel = "compte")
public interface CompteRepository extends JpaRepository<Compte, Long> {
    
    /**
     * Recherche de comptes par type
     * @param type le type de compte (EPARGNE ou COURANT)
     * @return la liste des comptes du type spécifié
     */
    @RestResource(path = "/byType")
    List<Compte> findByType(@Param("t") TypeCompte type);
}
