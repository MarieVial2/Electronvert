package linky;


/**
 *
 * @author Changmei KE
 */
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

/**
 * Simulateur Linky pour un compteur à tarif plein.
 * Génère des relevés mensuels cumulés avec un seul index.
 */
public class SimulateurLinkyPlein extends SimulateurLinky {

    private int indexCourant;

    public SimulateurLinkyPlein(int indexInitial) {
        this.indexCourant = indexInitial;
    }

    @Override
    public void genererFichier(String nomFichier,
                               LocalDate dateDebut,
                               int nbMois) throws IOException {

        LocalDate dateCourante = dateDebut;

        try (FileWriter writer = new FileWriter(nomFichier)) {

            for (int i = 1; i <= nbMois; i++) {

                int augmentation = AUGMENTATION_MIN
                        + random.nextInt(AUGMENTATION_MAX - AUGMENTATION_MIN + 1);

                indexCourant += augmentation;

                writer.write(i + "|" + "test" + "|"
                        + dateCourante.format(FORMAT_DATE) + "|"
                        + indexCourant + "\n");

                dateCourante = dateCourante.plusMonths(1);
            }
        }
    }
}
