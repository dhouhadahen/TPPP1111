package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Plongeur extends Personne {
    private int niveau;
    private GroupeSanguin groupe;
    private List<Licence> licences = new ArrayList<>();

    public Plongeur(String numeroINSEE, String nom, String prenom, String adresse, String telephone, LocalDate naissance, int niveau, GroupeSanguin groupe) {
        super(numeroINSEE, nom, prenom, adresse, telephone, naissance);
        this.niveau = niveau;
        this.groupe = groupe;
    }

    public void ajouteLicence(String numero, LocalDate delivrance, Club club) {
        Licence l = new Licence(this, numero, delivrance, club);
        licences.add(l);
    }

    public Licence derniereLicence() {
        if (licences.isEmpty()) {
            return null;
        }
        return licences.get(licences.size() - 1);
    }
}