package ma.rest.spring.projections;

import ma.rest.spring.entities.Client;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection pour les détails du client affichant uniquement nom et email
 */
@Projection(name = "clientDetails", types = {Client.class})
public interface ClientProjection {
    /**
     * @return le nom du client
     */
    String getNom();
    
    /**
     * @return l'email du client
     */
    String getEmail();
}
