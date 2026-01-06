/**
 * Entité représentant un compte bancaire
 * Liée à un client propriétaire par une relation ManyToOne
 * 
 * @author Ilyas MICHICH
 * @version 1.0.0
 */
package org.example.tp11spring.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

/**
 * Modèle de données pour un compte bancaire
 * @author Ilyas MICHICH
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompteBancaire {
    /** Identifiant unique du compte généré automatiquement */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identifiant;
    
    /** Montant disponible sur le compte en dirhams */
    private double montantDisponible;

    /** Date d'ouverture du compte */
    @Temporal(TemporalType.DATE)
    private Date dateOuverture;

    /** Catégorie du compte (COURANT ou EPARGNE) */
    @Enumerated(EnumType.STRING)
    private CategorieCompte categorie;

    /** Client propriétaire du compte */
    @ManyToOne
    @JoinColumn(name = "proprietaire_id")
    @ToString.Exclude
    private ClientBanque proprietaire;
}
