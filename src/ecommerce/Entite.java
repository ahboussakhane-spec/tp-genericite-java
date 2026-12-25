package ecommerce;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Classe mère de tous les objets gérés par un repository. */
public class Entite {
    private int id;

    public Entite(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    /** Formate un montant : 8500.0 -> "8500 DH", 99.5 -> "99.5 DH". */
    protected static String formaterMontant(double valeur) {
        DecimalFormat format = new DecimalFormat("0.##", DecimalFormatSymbols.getInstance(Locale.US));
        return format.format(valeur) + " DH";
    }

    @Override
    public String toString() {
        return String.valueOf(id);
    }
}
