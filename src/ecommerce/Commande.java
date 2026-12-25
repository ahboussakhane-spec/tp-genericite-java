package ecommerce;

public class Commande extends Entite {
    private double montant;

    public Commande(int id, double montant) {
        super(id);
        this.montant = montant;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    @Override
    public String toString() {
        return getId() + " - " + formaterMontant(montant);
    }
}
