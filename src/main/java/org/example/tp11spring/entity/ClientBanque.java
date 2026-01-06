/**
 * Entité représentant un client de la banque
 * Liée aux comptes bancaires par une relation OneToMany
 * 
 * @author Ilyas MICHICH
 * @version 1.0.0
 */
package org.example.tp11spring.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import jakarta.persistence.*;
import java.util.List;

/**
 * Modèle de données pour un client bancaire
 * @author Ilyas MICHICH
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientBanque {
    /** Identifiant unique du client généré automatiquement */
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identifiant;
    
    /** Nom complet du client */
    private String nomComplet;
    
    /** Adresse email du client */
    private String adresseEmail;
    
    /** Liste des comptes bancaires associés au client */
    @OneToMany(mappedBy = "proprietaire")
    @ToString.Exclude
    private List<CompteBancaire> comptesAssocies;
}
