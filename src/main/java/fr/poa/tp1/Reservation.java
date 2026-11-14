/*
 * ZAMMIT Douaa — N° étudiant : 82603516
 */

package fr.poa.tp1;

public record Reservation(Joueur joueur,Creneau creneau) {
    // Constructeur compact : vérifie que le joueur et le créneau sont obligatoires
    public Reservation{
        if(joueur==null || creneau == null){
            throw new NullPointerException("Il faut entrer un joeur et un creneau valides ");
        }
    }
    // Retourne le prix de la réservation selon le tarif du joueur
    public  Montant prix(){
        return Tarif.prix(joueur, creneau);  
     }
    
}
