package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

public class DiplomeDeMoniteur {
    @Getter
    private int numeroDiplome;
    @Getter
    private Plongeur possesseur;
    private List<Embauche> embauches = new ArrayList<>();

    public DiplomeDeMoniteur(Plongeur possesseur, int numeroDiplome) {
        this.possesseur = possesseur;
        this.numeroDiplome = numeroDiplome;
    }

    public Club employeurActuel() {
        if (embauches.isEmpty()) {
            return null;
        }
        Embauche derniere = embauches.get(embauches.size() - 1);
        if (derniere.estTerminee()) {
            return null;
        }
        return derniere.getEmployeur();
    }

    public void nouvelleEmbauche(Club employeur, LocalDate debutNouvelle) {
        // S'il y a déjà une embauche en cours, on la termine la veille
        Club actuel = employeurActuel();
        if (actuel != null) {
            Embauche derniere = embauches.get(embauches.size() - 1);
            derniere.terminer(debutNouvelle.minusDays(1));
        }
        
        Embauche e = new Embauche(debutNouvelle, this, employeur);
        embauches.add(e);
    }

    public List<Embauche> emplois() {
        return embauches;
    }
}