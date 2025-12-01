package FFSSM;

import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Club {
    private DiplomeDeMoniteur president;
    private String nom;
    private String adresse;
    private String telephone;
    private Set<Plongee> activites = new HashSet<>();

    public Club(DiplomeDeMoniteur president, String nom, String adresse) {
        this.president = president;
        this.nom = nom;
        this.adresse = adresse;
    }

    public Set<Plongee> plongeesNonConformes() {
        Set<Plongee> nonConformes = new HashSet<>();
        for (Plongee p : activites) {
            if (!p.estConforme()) {
                nonConformes.add(p);
            }
        }
        return nonConformes;
    }

    public void organisePlongee(Plongee p) {
        activites.add(p);
    }

    @Override
    public String toString() {
        return "Club{" + "nom=" + nom + ", adresse=" + adresse + '}';
    }
}