/**
 * Cette classe fait la manipulation d'un fichier JSON en suivant les exigences du projet Sprint 2 et quelque exigences du sprint 1
 * du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ArchitecteTest {
    AnalyseurJson fichier;
    Architecte architecte;

    @BeforeEach
    void setUp() throws IOException, ParseException {
        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
        architecte = new Architecte();
    }

    @AfterEach
    void tearDown() {
        fichier = null;
        architecte = null;
    }

    @Test
    void recupererCycle() {
        String cycle1 = "";
        String cycle2 = null;
        String cycle3 = "2021-2023";

        //Assertions.assertEquals(cycle1, cycle3);
        Assertions.assertNotEquals(cycle1, cycle3);
        System.out.println(architecte.recupererCycle());
    }

    @Test
    void statusCompletArch() throws ParseException {
        String cycle1 = "2021-2023";
        String cycle2 = "2018-2020";
        String cycle3 = "2016-2018";

        Assertions.assertFalse(architecte.statusCompletArch());
        Assertions.assertFalse(architecte.statusCompletArch());
        Assertions.assertFalse(architecte.statusCompletArch());
    }

    @Test
    void msgErreurCycleArchInvalide() {
        String message1 = "";
        String message3 = null;
        String message2 = "Cycle non valide.";

        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide());
        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide());
        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide());

    }

    @Test
    void msgErreurs() {
        assertThrows(ParseException.class, () -> {
            architecte.msgErreurs();
            System.out.println(architecte.msgErreurs());
        });

    }

    @Test
    void creationDeFichierDeSortieArch() {

        assertThrows(ParseException.class, () -> {
            architecte.creationDeFichierDeSortieArch();
            System.out.println(architecte.creationDeFichierDeSortieArch());
        });
        assertThrows(IOException.class, () -> {
            architecte.creationDeFichierDeSortieArch();
        });
    }

    @Test
    void creerFichierSortieCycleInvalide() {
        String cycle1 = "2021-2023";
        String cycle2 = "2018-2020";
        String cycle3 = "2016-2018";

        assertThrows(ParseException.class, () -> {
            architecte.creerFichierSortieCycleInvalide(cycle1);
            System.out.println(architecte.creationDeFichierDeSortieArch());
        });
    }
}