package FFSSM;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Licence {
    private Plongeur possesseur;
    private String numero;
    private LocalDate delivrance;
    private Club club;

    public Licence(Plongeur possesseur, String numero, LocalDate delivrance, Club club) {
        this.possesseur = possesseur;
        this.numero = numero;
        this.delivrance = delivrance;
        this.club = club;
    }

    /**
     * Est-ce que la licence est valide à la date indiquée ?
     * Valide 1 an (date délivrance incluse, date anniversaire exclue).
     */
    public boolean estValide(LocalDate d) {
        LocalDate expiration = delivrance.plusYears(1);
        return !d.isBefore(delivrance) && d.isBefore(expiration);
    }
}