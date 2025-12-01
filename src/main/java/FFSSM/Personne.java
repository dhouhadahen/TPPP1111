package FFSSM;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public abstract class Personne {
    private String numeroINSEE;
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private LocalDate naissance;

    public Personne(String numeroINSEE, String nom, String prenom, String adresse, String telephone, LocalDate naissance) {
        this.numeroINSEE = numeroINSEE;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.naissance = naissance;
    }
}