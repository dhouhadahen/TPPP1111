package FFSSM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class LicenceTest {

    Plongeur plongeur;
    Club club;

    @BeforeEach
    public void setUp() {
        plongeur = new Plongeur("123456", "Dupont", "Jean", "Rue de la Mer", "0102030405", LocalDate.of(1990, 1, 1), 1, GroupeSanguin.APLUS);
        // On a besoin d'un club bidon pour créer une licence
        DiplomeDeMoniteur president = new DiplomeDeMoniteur(plongeur, 100);
        club = new Club(president, "Club Test", "Adresse Test");
    }

    @Test
    public void testLicenceValide() {
        LocalDate dateDelivrance = LocalDate.of(2023, 1, 1);
        
        // On crée une licence manuellement ou via le plongeur
        Licence licence = new Licence(plongeur, "L1", dateDelivrance, club);

        // Valide le jour même
        assertTrue(licence.estValide(dateDelivrance), "La licence doit être valide le jour de sa délivrance");
        
        // Valide 6 mois plus tard
        assertTrue(licence.estValide(LocalDate.of(2023, 6, 1)), "La licence doit être valide 6 mois après");
        
        // Invalide 1 an et 1 jour plus tard
        assertFalse(licence.estValide(LocalDate.of(2024, 1, 2)), "La licence ne doit plus être valide après 1 an");
        
        // Invalide avant la délivrance
        assertFalse(licence.estValide(LocalDate.of(2022, 12, 31)), "La licence n'est pas valide avant sa délivrance");
    }
}