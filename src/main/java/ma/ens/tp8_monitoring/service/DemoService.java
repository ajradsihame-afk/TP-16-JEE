package ma.ens.tp8_monitoring.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Service métier responsable du traitement des données.
 *
 * Cette classe illustre :
 * - L'utilisation du logging (SLF4J)
 * - L'utilisation de Micrometer pour exposer des métriques
 *   (exploitées par des outils comme Prometheus ou Actuator)
 */
@Service
public class DemoService {

    // Logger pour tracer les événements importants de l'application
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    // Compteur Micrometer pour suivre le nombre de requêtes traitées
    private final Counter requestCounter;

    /**
     * Constructeur avec injection du MeterRegistry.
     *
     * MeterRegistry est fourni par Spring Boot Actuator et permet
     * d'enregistrer des métriques personnalisées.
     */
    public DemoService(MeterRegistry meterRegistry) {
        // Création d'un compteur nommé "custom.requests.count"
        this.requestCounter = meterRegistry.counter("custom.requests.count");
    }

    /**
     * Méthode simulant un traitement métier.
     *
     * Elle :
     * - log le début et la fin du traitement
     * - incrémente un compteur de monitoring
     * - simule un délai (latence) pour observer le comportement
     *
     * @return message indiquant que le traitement est terminé
     */
    public String processData() {

        // Log du démarrage du traitement
        logger.info("Demarrage du traitement des donnees");

        // Incrémentation du compteur à chaque appel
        requestCounter.increment();

        try {
            // Simulation d'un traitement long (500 ms)
            Thread.sleep(500);

        } catch (InterruptedException e) {

            // Log de l'erreur en cas d'interruption
            logger.error("Erreur dans le traitement", e);

            // Restauration de l'état d'interruption du thread
            Thread.currentThread().interrupt();
        }

        // Log de fin de traitement
        logger.info("Traitement termine avec succes");

        // Résultat retourné au contrôleur
        return "Traitement effectue";
    }
}