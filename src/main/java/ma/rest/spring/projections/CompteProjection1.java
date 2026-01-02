package ma.rest.spring.projections;

import ma.rest.spring.entities.Compte;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection simplifiée affichant uniquement le solde du compte
 */
@Projection(name = "solde", types = {Compte.class})
public interface CompteProjection1 {
    /**
     * @return le solde du compte
     */
    double getSolde();
}
