
package model.releve;

import java.time.LocalDate;

public class ReleveClassique extends Releve {

    private final double indexCumulPlein;

    public ReleveClassique(LocalDate dateReleve, double indexCumulPlein) {
        super(dateReleve);
        this.indexCumulPlein = indexCumulPlein;
    }

    @Override
    public double getConsommationPleine(Releve relevePrecedent) {
        if (relevePrecedent == null) return indexCumulPlein;
        return indexCumulPlein - ((ReleveClassique) relevePrecedent).indexCumulPlein;
    }

    @Override
    public double getConsommationCreuse(Releve relevePrecedent) {
        return 0;
    }

    @Override
    public String toString() {
        return "ReleveClassique [date=" + getDateReleve() +
               ", indexCumulPlein=" + indexCumulPlein + "]";
    }
}

