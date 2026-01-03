package linky;

/**
 *
 * @author Changmei KE
 */



import java.io.IOException;
import java.time.LocalDate;

public class MainSimulation {

    public static void main(String[] args) {

        try {
            SimulateurLinky simulateur;

            // Tarif plein
            simulateur = new SimulateurLinkyPlein(1500);
            simulateur.genererFichier(
                    "db/releves_plein.txt",
                    LocalDate.of(2025, 1, 1),
                    12
            );

            // HP / HC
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
