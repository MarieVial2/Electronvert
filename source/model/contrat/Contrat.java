
package model.contrat;

import java.time.LocalDate;
import model.releve.Releve;

/**
 * @author Changmei KE
 * 
 * Classe abstraite représentant un contrat d'électricité.
 * <p>
 * Un contrat est lié à un client et permet de calculer les factures
 * à partir des relevés de compteur Linky.
 * </p>
 */
public abstract class Contrat {

    /* ===================== */
    /* Constantes (SAE)      */
    /* ===================== */

    // Types de contrat
    public static final String CLASSIQUE = "Classique";
    public static final String ECHEANCIER = "Echeancier";

    // Types de tarif
    public static final String PLEIN = "Plein";
    public static final String HP_HC = "HP_HC";

    // Modes de facturation
    public static final String MENSUEL = "Mensuel";
    public static final String ECHEANCIER_11 = "Echeancier_11";

    /* ===================== */
    /* Gestion des identifiants */
    /* ===================== */

    // Compteur pour générer automatiquement les id
    private static int compteur = 1;

    // Identifiant unique du contrat (non modifiable)
    private final int idContrat;
  
    private LocalDate dateSouscription;
    private String typeContrat;
    private String typeTarif;
    private String modeFacturation;
    
    public Contrat(LocalDate dateSouscription,
                   String typeContrat,
                   String typeTarif,
                   String modeFacturation) {

        this.idContrat = compteur++;
        this.dateSouscription = dateSouscription;
        this.typeContrat = typeContrat;
        this.typeTarif = typeTarif;
        this.modeFacturation = modeFacturation;
    }


    public final int getIdContrat() {
        return idContrat;
    }

    public LocalDate getDateSouscription() {
        return dateSouscription;
    }

    public void setDateSouscription(LocalDate dateSouscription) {
        this.dateSouscription = dateSouscription;
    }

    public String getTypeContrat() {
        return typeContrat;
    }

    public void setTypeContrat(String typeContrat) {
        this.typeContrat = typeContrat;
    }

    public String getTypeTarif() {
        return typeTarif;
    }

    public void setTypeTarif(String typeTarif) {
        this.typeTarif = typeTarif;
    }

    public String getModeFacturation() {
        return modeFacturation;
    }

    public void setModeFacturation(String modeFacturation) {
        this.modeFacturation = modeFacturation;
    }

    /**
     * Calcule le montant de la facture à partir d'un relevé courant
     * et du relevé précédent.
     *
     * @param releve releve courant du compteur
     * @param relevePrecedent releve précédent servant au calcul de la consommation
     * @return le montant de la facture calculée
     */
    public abstract double calculerFacture(Releve releve, Releve relevePrecedent);

     /**
     * Retourne une représentation textuelle du contrat.
     *
     * @return une chaîne de caractères décrivant le contrat
     */
    @Override
    public final String toString() {
        return "Contrat {" +
                "id=" + idContrat +
                ", type='" + typeContrat + '\'' +
                ", tarif='" + typeTarif + '\'' +
                ", modeFacturation='" + modeFacturation + '\'' +
                ", dateSouscription=" + dateSouscription +
                '}';
    }

     /**
     * Compare ce contrat à un autre objet.
     * Deux contrats sont égaux s'ils ont le même identifiant.
     *
     * @param o l'objet à comparer
     * @return true si les contrats ont le même identifiant, false sinon
     */
    @Override
    public boolean equals(Object o) {
    if (this == o) {
        return true;
    }
    if (!(o instanceof Contrat)) {
        return false;
    }
    Contrat contrat = (Contrat) o;
    return idContrat == contrat.idContrat;
    }

    
     /**
     * Retourne le hash code du contrat.
     *
     * @return le hash code basé sur l'identifiant du contrat
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(idContrat);
    }

}
