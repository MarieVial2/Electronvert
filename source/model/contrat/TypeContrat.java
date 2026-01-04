/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.contrat;

/**
 *
 * @author vialm
 */
public class TypeContrat {

    public String getNom() {
        return nom;
    }

    public double getTarif() {
        return tarif;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    private String nom;
    private double tarif;
}
