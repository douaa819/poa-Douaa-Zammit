/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */


package fr.poa.tp2;

public record Resultat(Match match, int butsDomicile, int butsExterieur) {

    

    public Resultat{
        if(match==null){
            throw new NullPointerException("le mach est obligatoire");
        }

        if (butsDomicile<0 || butsExterieur<0){
            throw new IllegalArgumentException("Un nombre de buts négatif est refusé");
        }
    }


    public int differenceDe(Equipe equipe){
        if (!(match.concerne(equipe))){
            throw new IllegalArgumentException("cette equipe doit jouer ce match");
        }
        if (equipe.equals(match.domicile())) {
            return butsDomicile - butsExterieur;
        }
        return butsExterieur - butsDomicile;
    }

    public int pointsDe(Equipe equipe){
         
        int difference = differenceDe(equipe);

        if (difference > 0) {
            return 3;
        }

        if (difference == 0) {
            return 1;
        }

        return 0;
    }
    





} 


    

