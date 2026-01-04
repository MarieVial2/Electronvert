package model.utilisateurs;
/**
 *Classe heritant d'utilisateur,
 * Sert de classe de base pour les administrateurs
 * @author Jounaid Mazni
 */
public class Entreprise extends Utilisateur {
    private String nomEntreprise;

    public Entreprise(String nom, String prenom, String email, int motDePasse) {
        super(nom, prenom, email, motDePasse);
    }
}