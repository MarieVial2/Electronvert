package linky;

/**
 *
 * @author Changmei KE
 * 
 *  * Classe principale de simulation du compteur Linky.
 * Elle génère des fichiers de relevés mensuels cumulés
 * pour les contrats tarif plein et heures pleines / heures creuses.
 *
 * Ces fichiers seront ensuite utilisés pour calculer les factures.
 */



import java.io.IOException;
import java.time.LocalDate;

public class MainSimulation {

    public static void main(String[] args) {

        try {
            SimulateurLinky simulateur;

             // Simulation d'un compteur Linky en tarif plein
            simulateur = new SimulateurLinkyPlein(1500);
            simulateur.genererFichier(
                    "db/releves_plein.txt",
                    LocalDate.of(2025, 1, 1),
                    12
            );

             // Simulation d'un compteur Linky en heures pleines / heures creuses
            simulateur = new SimulateurLinkyHPHC(900, 600);
            simulateur.genererFichier(
                    "db/releves_hphc.txt",
                    LocalDate.of(2025, 1, 1),
                    12
            );

        } catch (IOException e) {
            System.out.println("Erreur génération fichiers");
        }
    }
}
