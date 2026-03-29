package ma.ens.tp8_monitoring.controller;

import ma.ens.tp8_monitoring.service.DemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur REST exposant des endpoints pour tester le monitoring.
 * Cette classe agit comme point d'entrée HTTP de l'application.
 */
@RestController
public class DemoController {

    // Service métier injecté pour déléguer la logique de traitement
    private final DemoService service;

    /**
     * Constructeur avec injection de dépendance.
     * Spring injecte automatiquement une instance de DemoService.
     */
    public DemoController(DemoService service) {
        this.service = service;
    }

    /**
     * Endpoint HTTP GET accessible via /process
     * Permet de déclencher un traitement métier côté service.
     *
     * Exemple d'appel : http://localhost:8080/process
     *
     * @return résultat du traitement retourné par le service
     */
    @GetMapping("/process")
    public String process() {
        // Appel de la logique métier dans le service
        return service.processData();
    }
}