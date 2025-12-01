package FFSSM;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Plongee {
    private Site lieu;
    private DiplomeDeMoniteur chefDePalanquee;
    private LocalDate date;
    private int profondeur;
    private int duree;
    private Set<Plongeur> palanquee = new HashSet<>();

    public Plongee(Site lieu, DiplomeDeMoniteur chefDePalanquee, LocalDate date, int profondeur, int duree) {
        this.lieu = lieu;
        this.chefDePalanquee = chefDePalanquee;
        this.date = date;
        this.profondeur = profondeur;
        this.duree = duree;
    }

    public void ajouteParticipant(Plongeur participant) {
        palanquee.add(participant);
    }

    public boolean estConforme() {
        for (Plongeur p : palanquee) {
            Licence l = p.derniereLicence();
            // Si pas de licence ou licence invalide à la date de la plongée -> Non conforme
            if (l == null || !l.estValide(this.date)) {
                return false;
            }
        }
        return true;
    }
}