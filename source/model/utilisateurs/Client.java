/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.utilisateurs;


import java.util.Date;
import model.contrat.TypeContrat;
import model.facture.ModeFacturation;


/**
 *
 * @author vialm
 */
public class Client extends Utilisateur {
    private int id;
    private Date dateSouscription;
    private Date dateFinContrat;
    private TypeContrat typeContrat;
    private ModeFacturation modeFacturation;


    public Client(String nom, String prenom, String email, Date dateSouscription, Date dateFinContrat, TypeContrat typeContrat, ModeFacturation modeFacturation, int motDePasse) {

        super(nom, prenom, email, motDePasse);
        this.dateSouscription = new Date();
        this.dateFinContrat = dateFinContrat;
        this.typeContrat = typeContrat;
        this.modeFacturation = modeFacturation;

    }


    /**
     *Constructeur simple pour créer un client avec mot de passe déjà hashé.
     * @author Jounaid
     */
    public Client(String nom, String prenom, String email, int motDePasse){
        super(nom, prenom, email, motDePasse);
        this.dateSouscription = new Date();

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id=id;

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
