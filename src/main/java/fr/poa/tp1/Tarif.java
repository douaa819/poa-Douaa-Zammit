
/*
 * ZAMMIT Douaa — N° étudiant : 82603516
 */
package fr.poa.tp1;

public class Tarif {

    // Calcule le prix d'un créneau selon le type de joueur
    public static Montant prix(Joueur joueur, Creneau creneau) {

        // Détermine le tarif horaire en centimes selon le type de joueur
        int tarifHoraire = switch (joueur) {

            // Un abonné ne paie rien
            case Abonne a -> 0;

            // Un étudiant paie 7,50 € par heure
            case Etudiant e -> 750;

            // Un invité paie selon l'heure de début du créneau
            case Invite i -> creneau.debut().enMinutes() < 12 * 60
                    ? 1050
                    : 1400;
        };

        // Calcule la durée du créneau en minutes.
        int duree = creneau.dureeEnMinutes();

        // Calcule le prix en centimes avec une division entière
        // qui réalise l'arrondi au centime inférieur
        int prixEnCentimes = tarifHoraire * duree / 60;

        // Retourne le prix sous forme d'un objet Montant
        return new Montant(prixEnCentimes);
    }
}
