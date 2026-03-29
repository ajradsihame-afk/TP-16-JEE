package ma.ens.tp8_monitoring.config;

import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuration dédiée au logging de l'application.
 *
 * Annotée avec @Configuration pour indiquer à Spring qu'elle
 * peut contenir des définitions de beans ou des configurations globales.
 *
 * Pour le moment, cette classe est vide, mais elle peut être utilisée
 * ultérieurement pour :
 * - configurer des interceptors de logs
 * - personnaliser le format des logs
 * - ajouter des filtres (ex : log des requêtes HTTP)
 * - intégrer des outils de monitoring (ex : Sleuth, Zipkin)
 */
@Configuration
public class LoggingConfig {

    // Exemple futur :
    // Tu peux ajouter ici des beans liés au logging si nécessaire
    // @Bean
    // public SomeLoggingBean loggingBean() {
    //     return new SomeLoggingBean();
    // }

}