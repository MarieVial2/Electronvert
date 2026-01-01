
package model;

import java.time.LocalDate;

public abstract class Contrat {

    // Constantes pour les types de contrat
    public static final String CLASSIQUE = "Classique";
    public static final String ECHEANCIER = "Echeancier";

    // Constantes pour les types de tarif
    public static final String PLEIN = "Plein";
    public static final String HP_HC = "HP_HC";

    // Constantes pour les modes de facturation
    public static final String MENSUEL = "Mensuel";
    public static final String ECHEANCIER_11 = "Echeancier_11";

    // Compteur statique
    private static int cpt = 1;

    // Identifiant non modifiable
    private final int idContrat;

    private LocalDate dateSouscription;
    private String typeContrat;
    private String typeTarif;
    private String modeFacturation;

    public Contrat(LocalDate dateSouscription,
                   String typeContrat,
                   String typeTarif,
                   String modeFacturation) {

        this.idContrat = cpt++;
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

    // Méthode abstraite (polymorphisme)
    public abstract double calculerFacture(Releve releve);

    // Méthode finale : même affichage pour tous les contrats
    @Override
    public final String toString() {
        return "Contrat [id=" + idContrat +
                ", type=" + typeContrat +
                ", tarif=" + typeTarif +
                ", mode=" + modeFacturation +
                ", début=" + dateSouscription + "]";
    }
    
    // equals et hashCode basés sur idContrat
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Contrat autre = (Contrat) obj;
        return this.idContrat == autre.idContrat;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idContrat);
    }
}
