package ma.rest.spring.projections;

import ma.rest.spring.entities.Compte;
import ma.rest.spring.entities.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection détaillée affichant le solde et le type de compte
 */
@Projection(name = "mobile", types = {Compte.class})
public interface CompteProjection2 {
    /**
     * @return le solde du compte
     */
    double getSolde();
    
    /**
     * @return le type de compte
     */
    TypeCompte getType();
}
