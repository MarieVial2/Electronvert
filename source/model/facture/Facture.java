/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.facture;

import java.util.Date;

/**
 * Le modèle de Facture
 * @author p2510730 Marie Vial
 */
public class Facture {
    private int id;
    private String email;
    private Date dateEmission;
    private Statut statut;
    private double montantTotal;
/**
 * Le constructeur de Facture
 * @param email l'email du client
 * @param montantTotal le montant de la facture
 * @author p2510730 Marie Vial
 */
    public Facture(String email, double montantTotal) {
        this.email = email;
        this.dateEmission = new Date();
        this.statut = Statut.EMISE;
        this.montantTotal = montantTotal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    

    public Date getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(Date dateEmission) {
        this.dateEmission = dateEmission;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
    }

    @Override
    public String toString() {
        return "Facture N°"+ getId()+ 
                "\nMontant total : "+getMontantTotal()+ "€" +
                "\nStatut : "+getStatut();
    }
    
    
    
}
