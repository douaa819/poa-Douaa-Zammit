/*
 * ZAMMIT Douaa — N° étudiant : 82603516
 */
package fr.poa.tp1;

public record Invite(String nom, Abonne parrain) implements Joueur {
    // Vérifie qu'un invité possède obligatoirement un parrain
    public Invite{
        if(parrain== null){
        throw new NullPointerException("Un invite doit avoir un parrain");
    }

    }
    
    
}
