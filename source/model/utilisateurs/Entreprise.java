package model.utilisateurs;

public class Entreprise extends Utilisateur {
    private String nomEntreprise;

    public Entreprise(String nom, String prenom, String email, String motDePasse) {
        super(nom, prenom, email, motDePasse);
    }
}