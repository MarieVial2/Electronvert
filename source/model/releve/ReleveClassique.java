
package model.releve;

import java.time.LocalDate;

public class ReleveClassique extends Releve {

    private final double indexCumulPlein;

    public ReleveClassique(String email, LocalDate dateReleve, double indexCumulPlein) {
        super(email, dateReleve);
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
        return "ReleveClassique [Client="+getEmail()+", date=" + getDateReleve() +
               ", indexCumulPlein=" + indexCumulPlein + "]";
    }
}

