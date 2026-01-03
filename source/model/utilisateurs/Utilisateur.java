package model.utilisateurs;


/*
 * @author Jounaid Mazni
 */

public abstract class Utilisateur {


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