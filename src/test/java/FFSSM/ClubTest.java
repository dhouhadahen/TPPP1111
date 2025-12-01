package FFSSM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.Set;

public class ClubTest {

    Club club;
    DiplomeDeMoniteur moniteur;
    Site site;

    @BeforeEach
    public void setUp() {
        Plongeur p = new Plongeur("123", "A", "B", "C", "D", LocalDate.now(), 1, GroupeSanguin.APLUS);
        moniteur = new DiplomeDeMoniteur(p, 101);
        club = new Club(moniteur, "Club des Dauphins", "Marseille");
        site = new Site("Site Test", "Details");
    }

    @Test
    public void testClubPlongeesNonConformes() {
        // 1. Création d'une plongée CONFORME
        Plongee pConforme = new Plongee(site, moniteur, LocalDate.of(2023, 5, 1), 20, 45);
        Plongeur plongeurReglo = new Plongeur("OK", "Reglo", "Jean", "Adr", "Tel", LocalDate.now(), 1, GroupeSanguin.APLUS);
        plongeurReglo.ajouteLicence("L1", LocalDate.of(2023, 1, 1), club); // Licence valide
        pConforme.ajouteParticipant(plongeurReglo);
        
        // 2. Création d'une plongée NON CONFORME
        Plongee pNonConforme = new Plongee(site, moniteur, LocalDate.of(2023, 5, 1), 20, 45);
        Plongeur plongeurPasReglo = new Plongeur("KO", "PasReglo", "Pierre", "Adr", "Tel", LocalDate.now(), 1, GroupeSanguin.APLUS);
        // Pas de licence ajoutée ici !
        pNonConforme.ajouteParticipant(plongeurPasReglo);

        // 3. Le club organise les deux
        club.organisePlongee(pConforme);
        club.organisePlongee(pNonConforme);

        // 4. Test
        Set<Plongee> listeNonConforme = club.plongeesNonConformes();
        
        assertEquals(1, listeNonConforme.size(), "Il ne doit y avoir qu'une seule plongée non conforme");
        assertTrue(listeNonConforme.contains(pNonConforme), "La liste doit contenir la plongée non conforme");
        assertFalse(listeNonConforme.contains(pConforme), "La liste ne doit pas contenir la plongée conforme");
    }
}