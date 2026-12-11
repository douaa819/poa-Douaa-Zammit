/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */
package fr.poa.tp3;

public class TarifStandard implements Tarif {

    // Constantes du tarif.
    private static final int MINUTES_GRATUITES = 30;
    private static final int DUREE_TRANCHE = 30;
    private static final int PRIX_TRANCHE = 100;

    @Override
    public int prix(Trajet trajet) {

        // On retire les 30 premières minutes gratuites.
        int minutesPayantes = Math.max(
                0,
                trajet.minutes() - MINUTES_GRATUITES
        );

        // Nombre de tranches de 30 minutes commencées.
        int nombreTranches =
                (minutesPayantes + DUREE_TRANCHE - 1) / DUREE_TRANCHE;

        // Prix total en centimes.
        return nombreTranches * PRIX_TRANCHE;
    }
}