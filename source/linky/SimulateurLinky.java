package linky;

/**
 *
 * @author Changmei KE
 */
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;


/**
 * Simulateur abstrait de compteur Linky
 */
public abstract class SimulateurLinky {

    protected static final DateTimeFormatter FORMAT_DATE =
            DateTimeFormatter.ofPattern("yyyy/MM/dd");

    protected static final int AUGMENTATION_MIN = 50;
    protected static final int AUGMENTATION_MAX = 200;

    protected Random random = new Random();

    /**
     * Génère un fichier de relevés
     * Le fichier est rempli automatiquement avec des valeurs de relevé
     * cumulées et croissantes, à raison d'une ligne par mois.
     * Chaque ligne représente un relevé mensuel à une date donnée.
   
     * @param nomFichier nom du fichier à générer (chemin inclus si nécessaire)
     * @param dateDebut  date du premier relevé généré
     * @param nbMois     nombre de mois à générer (une ligne par mois)
     * @throws IOException si une erreur survient lors de l'écriture du fichier
     */
      
    public abstract void genererFichier(String nomFichier,
                                         LocalDate dateDebut,
                                         int nbMois) throws IOException;
}