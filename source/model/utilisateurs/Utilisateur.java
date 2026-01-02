package model.utilisateurs;

import static model.utils.Validation.chaineValide;
import static model.utils.Validation.emailValide;
import static model.utils.Validation.validerChaine;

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
        if(chaineValide(prenom))
            this.nom = validerChaine(prenom);
        else
            throw new IllegalArgumentException("Le prenom est invalide (null ou vide ou contient un chiffre)!");
    
    }
    
    public void setNom(String nom) {
        if(chaineValide(nom))
            this.nom = validerChaine(nom);
        else
            throw new IllegalArgumentException("Le nom est invalide (null ou vide ou contient un chiffre)!");
    }


     public void setEmail(String email) {
        if(emailValide(email))
            this.nom = email;
        else
            throw new IllegalArgumentException("L'email n'a pas la forme correcte (exemple@nom.fr)!");
    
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