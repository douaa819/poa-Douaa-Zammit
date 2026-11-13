/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */
package fr.poa.tp1;

public record Horaire(int heures, int minutes) {

    // Constructeur compact pour valider les heures et minutes
    public Horaire {
        if (heures < 0 || heures > 23 ||
            minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("Argument invalide");
        }
    }

    // Convertit l'horaire en nombre de minutes depuis minuit
    public int enMinutes() {
        return heures * 60 + minutes;
    }

    // Compare deux horaires et renvoie true si l'horaire courant est antérieur à l'autre
    public boolean estAvant(Horaire autre) {
        return this.enMinutes() < autre.enMinutes();
    }

    // Redéfinit toString() pour afficher les heures et les minutes sur deux chiffres
    @Override
    public String toString() {
        return String.format("%02d:%02d", heures, minutes);
    }
}
