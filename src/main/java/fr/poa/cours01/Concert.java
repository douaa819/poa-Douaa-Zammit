
package fr.poa.cours01;

public class Concert {

    private final String nom;
    private final int capacite;
    private int placesVendues;

    public Concert(String nom, int capacite) {
        if (capacite <= 0) {
            throw new IllegalArgumentException("La capacité doit être positive");
        }

        this.nom = nom;
        this.capacite = capacite;
        this.placesVendues = 0;
    }

    public int placesRestantes() {
        return capacite - placesVendues;
    }

    public void vendrePlace() {
        if (placesRestantes() == 0) {
            throw new IllegalStateException("Le concert est complet");
        }

        placesVendues++;
    }
    public void annulerPlace() {
    if (placesVendues == 0) {
        throw new IllegalStateException("Aucune place à annuler");
    }

    placesVendues--;
}
}
