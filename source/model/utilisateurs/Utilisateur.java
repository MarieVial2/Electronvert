package model.utilisateurs;


/**
 * Classe abstraite représentant un utilisateur du système ElectronVert.
 * Sert de classe de base pour les clients et les administrateurs.
 * Contient les informations communes à tous les utilisateurs :
 * nom, prénom, email et mot de passe .
 * @author Jounaid Mazni
 */

public abstract class Utilisateur {

/**
 * Constructeur de l'utilisateur avec mot de passe déjà hashé.
 * Utilisé principalement lors du chargement des utilisateurs depuis les fichiers.
 *
 * @author Jounaid
 */

    public Utilisateur(String nom, String prenom, String email, int motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public int getmotDePasse() { return motDePasse; }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }


    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Utilisateur :\n" +
                "nom=\n" + nom +
                ", prenom=\n" + prenom +
                ", email=\n" + email;
    }

    private String nom;
    private String prenom;
    private String email;
    private int motDePasse;
}