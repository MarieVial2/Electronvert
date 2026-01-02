
package model.releve;

import java.time.LocalDate;

public class ReleveHPHC extends ReleveClassique {

    private final double indexCumulCreuse;

    public ReleveHPHC(LocalDate dateReleve, double indexCumulPlein, double indexCumulCreuse) {
        super(dateReleve, indexCumulPlein);
        this.indexCumulCreuse = indexCumulCreuse;
    }

    @Override
    public double getConsommationCreuse(Releve relevePrecedent) {
        if (relevePrecedent == null) return indexCumulCreuse;
        return indexCumulCreuse - ((ReleveHPHC) relevePrecedent).indexCumulCreuse;
    }

    @Override
    public String toString() {
        return "ReleveHPHC [date=" + getDateReleve() +
               ", indexCumulPlein=" + super.getConsommationPleine(null) +
               ", indexCumulCreuse=" + indexCumulCreuse + "]";
    }
}


