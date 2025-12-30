/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sae.model;

import java.util.Date;

/**
 *
 * @author vialm
 */
public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private Date dateSouscription;
    private Date dateFinContrat;
    private TypeContrat typeContrat;
    private ModeFacturation modeFacturation;


    public Client(String nom, String prenom, String email, Date dateSouscription, Date dateFinContrat, TypeContrat typeContrat, ModeFacturation modeFacturation) {
        
        
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.dateSouscription = dateSouscription;
        this.dateFinContrat = dateFinContrat;
        this.typeContrat = typeContrat;
        this.modeFacturation = modeFacturation;
        
    }
    
    public Client(String nom, String prenom, String email){
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.dateSouscription = new Date();
       
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id=id;
        
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
        return super.toString(); //To change body of generated methods, choose Tools | Templates.
    }
    
    
}
