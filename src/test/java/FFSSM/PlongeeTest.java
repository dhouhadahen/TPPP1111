package FFSSM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class PlongeeTest {

    Plongee plongee;
    Plongeur plongeur;
    Club club;

    @BeforeEach
    public void setUp() {
        plongeur = new Plongeur("123", "Dupont", "Jean", "Adr", "Tel", LocalDate.of(1990, 1, 1), 1, GroupeSanguin.APLUS);
        DiplomeDeMoniteur moniteur = new DiplomeDeMoniteur(plongeur, 101);
        club = new Club(moniteur, "Club Test", "Marseille");
        Site site = new Site("Calanque", "Belle eau");
        
        // Une plongée prévue le 1er Mai 2023
        plongee = new Plongee(site, moniteur, LocalDate.of(2023, 5, 1), 20, 45);
    }

    @Test
    public void testPlongeeConforme() {
        // Cas 1 : Plongeur sans licence -> Plongée non conforme
        plongee.ajouteParticipant(plongeur);
        assertFalse(plongee.estConforme(), "Plongée non conforme car plongeur sans licence");

        // Cas 2 : On ajoute une licence valide
        // Licence du 1er Janvier 2023, valide pour la plongée de Mai 2023
        plongeur.ajouteLicence("123", LocalDate.of(2023, 1, 1), club); 
        assertTrue(plongee.estConforme(), "Plongée conforme car licence valide");
    }

    @Test
    public void testPlongeeNonConformeDate() {
        // Cas 3 : Licence expirée
        // On remet le plongeur dans une nouvelle plongée en 2025
        Site site = new Site("X", "Y");
        DiplomeDeMoniteur chef = new DiplomeDeMoniteur(plongeur, 999);
        Plongee plongeeTardive = new Plongee(site, chef, LocalDate.of(2025, 1, 1), 20, 45);
        
        // Le plongeur a toujours sa licence de 2023 (donc périmée en 2025)
        plongeur.ajouteLicence("123", LocalDate.of(2023, 1, 1), club);
        plongeeTardive.ajouteParticipant(plongeur);
        
        assertFalse(plongeeTardive.estConforme(), "Plongée non conforme car licence expirée");
    }
}