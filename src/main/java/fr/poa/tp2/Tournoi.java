package fr.poa.tp2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Tournoi {

    private List<Equipe> equipes = new ArrayList<>();
    private Set<String> joueursInscrits = new HashSet<>();

    public Tournoi(){
    }


    
    public void inscrire(Equipe equipe) {
        if (equipe == null) {
        throw new NullPointerException("L'équipe est obligatoire");
        }

        if (!equipe.estComplete()) {
        throw new IllegalStateException("L'équipe doit avoir deux joueurs");
        }

        if (equipes.contains(equipe)) {
        throw new IllegalStateException("L'équipe est déjà inscrite");
        }

        for (String joueur : equipe.joueurs()) {
        if (joueursInscrits.contains(joueur)) {
            throw new IllegalStateException("Un joueur appartient déjà à une équipe inscrite");
            }
        }

        
        equipes.add(equipe);
        joueursInscrits.addAll(equipe.joueurs());

    }

    

    public List<Equipe> equipes(){
        return List.copyOf(equipes);

    }
    
}
