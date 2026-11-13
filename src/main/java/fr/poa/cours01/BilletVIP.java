
package fr.poa.cours01;

public class BilletVIP extends Billet {

    public BilletVIP(Concert concert, int prixBase) {
        super(concert, prixBase);
    }

    @Override
    public int prix() {
        return prixBase() * 150 / 100;
    }
}
