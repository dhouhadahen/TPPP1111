package FFSSM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class MoniteurTest {

    DiplomeDeMoniteur moniteur;
    Club club1, club2;

    @BeforeEach
    public void setUp() {
        Plongeur p = new Plongeur("123", "Nom", "Prenom", "Adr", "Tel", LocalDate.now(), 1, GroupeSanguin.APLUS);
        moniteur = new DiplomeDeMoniteur(p, 101);
        club1 = new Club(moniteur, "Club des Dauphins", "Marseille");
        club2 = new Club(moniteur, "Club des Requins", "Brest");
    }

    @Test
    public void testEmbaucheMoniteur() {
        // Pas d'employeur au début
        assertNull(moniteur.employeurActuel(), "Le moniteur ne doit pas avoir d'employeur au début");

        // Embauche au club 1
        LocalDate debut = LocalDate.of(2023, 1, 1);
        moniteur.nouvelleEmbauche(club1, debut);
        assertEquals(club1, moniteur.employeurActuel(), "L'employeur doit être club1");

        // Nouvelle embauche au club 2 -> doit clore l'embauche au club 1 automatiquement
        LocalDate debut2 = LocalDate.of(2023, 2, 1);
        moniteur.nouvelleEmbauche(club2, debut2);
        
        assertEquals(club2, moniteur.employeurActuel(), "Le nouvel employeur doit être club2");
        
        // Vérification que la première embauche est bien terminée
        // (On accède à la liste des emplois pour vérifier l'historique)
        assertTrue(moniteur.emplois().get(0).estTerminee(), "La première embauche doit être terminée");
    }
}