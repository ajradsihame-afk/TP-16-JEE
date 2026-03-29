package ma.ens.tp8_monitoring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Spring Boot.
 *
 * Cette classe permet de :
 * - démarrer l'application
 * - initialiser le contexte Spring
 * - activer l'auto-configuration
 *
 * L'annotation @SpringBootApplication combine :
 * - @Configuration : définit une classe de configuration
 * - @EnableAutoConfiguration : active la configuration automatique de Spring Boot
 * - @ComponentScan : scanne les composants (Controller, Service, etc.)
 */
@SpringBootApplication
public class Tp8MonitoringApplication {

	/**
	 * Point d'entrée de l'application (méthode main).
	 *
	 * SpringApplication.run() :
	 * - lance le serveur embarqué (Tomcat par défaut)
	 * - initialise le contexte Spring
	 * - démarre toute l'application
	 *
	 * @param args arguments de ligne de commande
	 */
	public static void main(String[] args) {

		// Démarrage de l'application Spring Boot
		SpringApplication.run(Tp8MonitoringApplication.class, args);
	}

}