
/*
 * ZAMMIT Douaa — N° étudiant : 82603516
 */
package fr.poa.tp1;

public class CreneauIndisponibleException extends RuntimeException {

    private final Reservation conflit;

    public CreneauIndisponibleException(String code, Reservation conflit) {
        super("Le terrain " + code + " est déjà réservé sur ce créneau.");
        this.conflit = conflit;
    }

    public Reservation conflit() {
        return conflit;
    }
}
