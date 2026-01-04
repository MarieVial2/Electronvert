/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.utilisateurs;


import java.util.Date;
import model.contrat.TypeContrat;
import model.facture.ModeFacturation;


/**
 * Modèle de Client
 * @author p2510730 Marie Vial
 */
public class Client extends Utilisateur {
    private Date dateSouscription;
    private Date dateFinContrat;
    private TypeContrat typeContrat;
    private ModeFacturation modeFacturation;

/**
 * Constructeur de Client
 * @param nom le nom du client
 * @param prenom le prénom du client
 * @param email l'email du client
 * @param dateFinContrat la date de fin de contrat
 * @param typeContrat le type de contrat
* @param modeFacturation le mode de facturation
 * @param motDePasse le mot de passe du client
 * @author p2510730 Marie Vial
 */
    public Client(String nom, String prenom, String email, Date dateFinContrat, TypeContrat typeContrat, ModeFacturation modeFacturation, int motDePasse) {

        super(nom, prenom, email, motDePasse);
        this.dateSouscription = new Date();
        this.dateFinContrat = dateFinContrat;
        this.typeContrat = typeContrat;
        this.modeFacturation = modeFacturation;

    }


    /**
     *Constructeur simple pour créer un client avec mot de passe déjà hashé.
     * @param nom le nom du client
    * @param prenom le prénom du client
    * @param email l'email du client
    * @param motDePasse le mot de passe du client
     * @author Jounaid
     */
    public Client(String nom, String prenom, String email, int motDePasse){
        super(nom, prenom, email, motDePasse);
        this.dateSouscription = new Date();

    }


    public Date getDateSouscription() {
        return dateSouscription;
    }

    public void setDateSouscription(Date dateSouscription) {
        this.dateSouscription = dateSouscription;
    }

    public Date getDateFinContrat() {
        return dateFinContrat;
    }

    public void setDateFinContrat(Date dateFinContrat) {
        this.dateFinContrat = dateFinContrat;
    }

    public TypeContrat getTypeContrat() {
        return typeContrat;
    }

    public void setTypeContrat(TypeContrat typeContrat) {
        this.typeContrat = typeContrat;
    }

    public ModeFacturation getModeFacturation() {
        return modeFacturation;
    }

    public void setModeFacturation(ModeFacturation modeFacturation) {
        this.modeFacturation = modeFacturation;
    }



    @Override
    public String toString() {
        return
                "nom=\n" + getNom() +
                        ", prenom=\n" + getPrenom() +
                        ", email=\n" + getEmail();
    }


}
