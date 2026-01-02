/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.facture.Facture;

/**
 *
 * @author vialm
 */
public class FactureController {
    private int compteur = 0;
    public Facture genererFacture(int idClient, double montantTotal){
        Facture facture = new Facture(idClient, montantTotal);
        compteur++;
        facture.setId(compteur);
        return facture;
    }
}
