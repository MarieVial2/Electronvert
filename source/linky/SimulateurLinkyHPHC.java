package linky;


/**
 *
 * @author Changmei KE
 */

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

/**
 * Simulateur Linky - Heures Pleines / Heures Creuses
 */
public class SimulateurLinkyHPHC extends SimulateurLinky {

    private int indexPlein;
    private int indexCreux;

    public SimulateurLinkyHPHC(int indexPleinInitial, int indexCreuxInitial) {
        this.indexPlein = indexPleinInitial;
        this.indexCreux = indexCreuxInitial;
    }

    @Override
    public void genererFichier(String nomFichier,
                               LocalDate dateDebut,
                               int nbMois) throws IOException {

        LocalDate dateCourante = dateDebut;

        try (FileWriter writer = new FileWriter(nomFichier)) {

            for (int i = 1; i <= nbMois; i++) {

                int consommationTotale = 100 + random.nextInt(150);

                int consoPlein = (int) (consommationTotale * 0.85);
                int consoCreux = consommationTotale - consoPlein;

                indexPlein += consoPlein;
                indexCreux += consoCreux;

                writer.write(i + "|"
                        + dateCourante.format(FORMAT_DATE) + "|"
                        + indexPlein + "|"
                        + indexCreux + "\n");

                dateCourante = dateCourante.plusMonths(1);
            }
        }
    }
}

