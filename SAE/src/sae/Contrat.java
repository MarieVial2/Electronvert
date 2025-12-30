
package sae;

import java.time.LocalDate;

public abstract class Contrat {
    
    public static final String CLASSIQUE = "Classique";
    public static final String ECHEANCIER = "Echeancier";

    public static final String PLEIN = "Plein";
    public static final String HP_HC = "HP_HC";
   
    public static final String MENSUEL = "Mensuel";
    public static final String ECHEANCIER_11 = "Echeancier_11";
    
    private int idContrat;
    private LocalDate dateSouscription;
    private String typeContrat;
    private String typeTarif;
    private String modeFacturation;

    public Contrat(int idContrat, LocalDate dateSouscription,
                   String typeContrat, String typeTarif, String modeFacturation) {
        this.idContrat = idContrat;
        this.dateSouscription = dateSouscription;
        this.typeContrat = typeContrat;
        this.typeTarif = typeTarif;
        this.modeFacturation = modeFacturation;
    }

    public int getIdContrat() { return idContrat; }
    public void setIdContrat(int idContrat) { this.idContrat = idContrat; }

    public LocalDate getDateSouscription() { return dateSouscription; }
    public void setDateSouscription(LocalDate dateSouscription) { this.dateSouscription = dateSouscription; }

    public String getTypeContrat() { return typeContrat; }
    public void setTypeContrat(String typeContrat) { this.typeContrat = typeContrat; }

    public String getTypeTarif() { return typeTarif; }
    public void setTypeTarif(String typeTarif) { this.typeTarif = typeTarif; }

    public String getModeFacturation() { return modeFacturation; }
    public void setModeFacturation(String modeFacturation) { this.modeFacturation = modeFacturation; }


    public abstract double calculerFacture(Releve releve);

    @Override
    public String toString() {
        return "Contrat [id=" + idContrat + ", type=" + typeContrat + ", tarif=" + typeTarif +
                ", mode=" + modeFacturation + ", début=" + dateSouscription + "]";
    }
}
