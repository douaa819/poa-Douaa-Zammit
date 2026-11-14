/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp1;

public record Creneau(Horaire debut, Horaire fin) {

    // Constructeur compact : vérifie que les deux horaires sont non null
    // et que le début est strictement avant la fin
    public Creneau {
        if (debut == null || fin == null) {
            throw new NullPointerException("Les horaires ne peuvent pas être null");
        }

        if (!debut.estAvant(fin)) {
            throw new IllegalArgumentException("Le début doit être avant la fin");
        }
    }

    // Calcule la durée du créneau en minutes
    public int dureeEnMinutes() {
        return fin.enMinutes() - debut.enMinutes();
    }

    // Vérifie si deux créneaux ont au moins une minute en commun
    public boolean chevauche(Creneau autre) {
        return this.debut.estAvant(autre.fin)
                && autre.debut.estAvant(this.fin);
    }
}