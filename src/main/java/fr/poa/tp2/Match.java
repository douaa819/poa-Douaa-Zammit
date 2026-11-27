/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */


package fr.poa.tp2;

public record Match(Equipe domicile, Equipe exterieur) {

    

    public Match {
        if(domicile==null || exterieur==null){
            throw new NullPointerException(" Les deux équipes sont obligatoires");
        }
        if(domicile.equals(exterieur)){
            throw new IllegalArgumentException("Une equipe ne joue pas contre elle meme");
        }
    } 

    boolean concerne(Equipe equipe){
        return equipe!=null &&
            (equipe.equals(exterieur) || equipe.equals(domicile));
           
        
    }
    
}
