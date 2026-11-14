/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp1;

public sealed interface Joueur permits Abonne, Etudiant, Invite {
    

    String nom();

    
}
