
package fr.poa.cours01;

public class BilletEtudiant extends Billet {

    public BilletEtudiant(Concert concert, int prixBase) {
        super(concert, prixBase);
    }

    @Override
    public int prix() {
        return prixBase() * 70 / 100;
    }
}
