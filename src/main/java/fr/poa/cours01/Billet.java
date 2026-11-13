
package fr.poa.cours01;

public abstract class Billet implements Vendable {

    private final Concert concert;
    private final int prixBase;

    protected Billet(Concert concert, int prixBase) {
        this.concert = concert;
        this.prixBase = prixBase;
    }

    public Concert concert() {
        return concert;
    }

    public int prixBase() {
        return prixBase;
    }

    public abstract int prix();
}
