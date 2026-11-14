
/*
 * ZAMMIT Douaa — N° étudiant : 82603516
 */
package fr.poa.tp1;

public record Montant(int centimes) {

    // Constante représentant un montant nul.
    public static final Montant ZERO = new Montant(0);

    // Constructeur compact : vérifie que le montant est positif ou nul.
    public Montant {
        if (centimes < 0) {
            throw new IllegalArgumentException("Il faut donner un montant valide");
        }
    }

    // Additionne deux montants et retourne un nouvel objet Montant.
    public Montant plus(Montant autre) {
        return new Montant(this.centimes + autre.centimes);
    }

    // Redéfinit toString() pour afficher le montant en euros et centimes.
    @Override
    public String toString() {
        return String.format("%d,%02d €", centimes / 100, centimes % 100);
    }
}
