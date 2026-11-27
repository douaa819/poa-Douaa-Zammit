
/*
 * ZAMMIT Douaa — N° étudiant : 82603516
 */
package fr.poa.tp1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Terrain {

    private final String code;
    private final List<Reservation> listeReservations;

    public Terrain(String code) {
        if (code == null) {
            throw new NullPointerException("Le code du terrain est obligatoire");
        }

        this.code = code;
        this.listeReservations = new ArrayList<>();
    }

    public String code() {
        return this.code;
    }

    @Override
    public boolean equals(Object autre) {
        if (this == autre) {
            return true;
        }

        if (!(autre instanceof Terrain terrain)) {
            return false;
        }

        return this.code.equals(terrain.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    // Enregistre une réservation si aucun créneau ne chevauche une réservation existante
    public Reservation reserver(Joueur joueur, Creneau creneau) {

        Reservation nouvelle = new Reservation(joueur, creneau);

        // Vérifier les réservations déjà présentes.
        for (Reservation existante : listeReservations) {

            if (existante.creneau().chevauche(creneau)) {
                throw new CreneauIndisponibleException(code, existante);
            }
        }

        // Ajouter la réservation seulement si aucun conflit n'existe
        listeReservations.add(nouvelle);

        return nouvelle;
    }

    // Retourne une copie non modifiable de la liste des réservations
    public List<Reservation> reservations() {
        return List.copyOf(listeReservations);
    }
    // Supprime la réservation si elle existe sinon lance une exception
    public void annuler(Reservation reservation) {
        if (!listeReservations.remove(reservation)) {
        throw new IllegalArgumentException("Réservation inconnue");
        }
    }

    //calcule la recette totale des reservations en cours 
    public Montant recette(){
        Montant total=Montant.ZERO;

        for (Reservation reservation : listeReservations){
            total=total.plus(reservation.prix());
        }
        return total;


    }
}

