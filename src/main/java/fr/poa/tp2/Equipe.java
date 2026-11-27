/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */



package fr.poa.tp2;


import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import fr.poa.tp1.Terrain;

import java.util.Objects;

public class Equipe {

    private String nom;
    private Set<String> joueurs = new TreeSet<>();

    public Equipe(String nom) {
       
        if(nom==null) {
            throw new NullPointerException("le nom de l'equipe est obligatiore");
        }
        if (nom.isBlank()){
            throw new IllegalArgumentException("Veuillez entrer un nom valide");
        }

        this.nom=nom;
    }

    public String nom() {
    return nom;
    }
   
    boolean ajouterJoueur(String joueur){
         if (joueur==null) {
            throw new NullPointerException("le joueur n existe pas");
        
         }

    if (joueurs.contains(joueur)) {
        return false;
    }

    if (joueurs.size()==2) {
        throw new IllegalStateException("l'equipe est complete");
    }

    return joueurs.add(joueur);
    
    }
        

    List<String> joueurs(){
       return List.copyOf(joueurs);
        

    }

    boolean estComplete(){
        return joueurs.size()==2;
            
    }
    
@Override
public boolean equals(Object obj) {
    if (this == obj){
        return true;}

        if (!(obj instanceof Equipe equipe)) {
            return false;
        }

        return this.nom.equals(equipe.nom);
    
}

@Override
public int hashCode() {
    return Objects.hash(nom);
}
    
}

