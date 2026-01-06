/**
 * Application Spring Boot pour la gestion bancaire avec Spring Data REST
 * Expose automatiquement les entités via une API REST HATEOAS
 * 
 * @author Ilyas MICHICH
 * @version 1.0.0
 */
package org.example.tp11spring;

import org.example.tp11spring.entity.CompteBancaire;
import org.example.tp11spring.entity.CategorieCompte;
import org.example.tp11spring.repository.DepotCompteBancaire;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import org.example.tp11spring.entity.ClientBanque;
import org.example.tp11spring.repository.DepotClientBanque;

/**
 * Classe principale de l'application Spring Boot
 * Configure et démarre le serveur REST pour la gestion bancaire
 * @author Ilyas MICHICH
 */
@SpringBootApplication
public class ApplicationGestionBancaire {

    /**
     * Point d'entrée de l'application
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(ApplicationGestionBancaire.class, args);
    }
    
    /**
     * Initialise les données de démonstration au démarrage
     * @param depotCompte Dépôt pour les comptes bancaires
     * @param depotClient Dépôt pour les clients
     * @param configRest Configuration REST pour exposer les IDs
     * @return CommandLineRunner pour l'initialisation
     */
    @Bean
    CommandLineRunner initialiserDonnees(DepotCompteBancaire depotCompte, DepotClientBanque depotClient, RepositoryRestConfiguration configRest){
        return args -> {
            /* Configuration pour exposer les identifiants dans les réponses JSON - Ilyas MICHICH */
            configRest.exposeIdsFor(CompteBancaire.class);
            configRest.exposeIdsFor(ClientBanque.class);
            
            /* Création des clients de démonstration */
            ClientBanque client1 = depotClient.save(new ClientBanque(null, "Mohamed", "mohamed@email.com", null));
            ClientBanque client2 = depotClient.save(new ClientBanque(null, "Fatima", "fatima@email.com", null));
            
            /* Création des comptes de démonstration pour chaque client */
            depotCompte.save(new CompteBancaire(null, Math.random()*9000, new Date(), CategorieCompte.EPARGNE, client1));
            depotCompte.save(new CompteBancaire(null, Math.random()*9000, new Date(), CategorieCompte.COURANT, client1));
            depotCompte.save(new CompteBancaire(null, Math.random()*9000, new Date(), CategorieCompte.EPARGNE, client2));

            /* Affichage des comptes créés dans la console - Ilyas MICHICH */
            depotCompte.findAll().forEach(compteBancaire -> {
                System.out.println("Compte créé: " + compteBancaire.toString());
            });
        };
    }
}
