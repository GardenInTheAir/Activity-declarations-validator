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

class ArchitecteTest {
    AnalyseurJson fichier;
    Architecte architecte;

    @BeforeEach
    void setUp() throws ParseException, IOException {
        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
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
        System.out.println(architecte.recupererCycle ());
    }

    @Test
    void statusCompletArch() throws ParseException {
        String cycle1 = "2021-2023";
        String cycle2 = "2018-2020";
        String cycle3 = "2016-2018";

        Assertions.assertFalse(architecte.statusCompletArch(cycle1));
        Assertions.assertFalse(architecte.statusCompletArch(cycle2));
        Assertions.assertFalse(architecte.statusCompletArch(cycle3));
    }

    @Test
    void msgErreurCycleArchInvalide() {
        String message1 = "";
        String cycle1 = "2021-2023";
        String cycle2 = "2018-2020";
        String cycle3 = "2016-2018";
        String message2 = "Cycle non valide.";

        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide(cycle1));
        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide(cycle2));
        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide(cycle3));

    }

    @Test
    void msgErreurs() throws ParseException {
        String cycle1 = "2021-2023";
        String cycle2 = "2018-2020";
        String cycle3 = "2016-2018";

        System.out.println(architecte.msgErreurs(cycle1));
        System.out.println(architecte.msgErreurs(cycle2));
        System.out.println(architecte.msgErreurs(cycle3));
    }

    @Test
    void creationDeFichierDeSortieArch() throws ParseException, IOException {
        String cycle1 = "2021-2023";
        String cycle2 = "2018-2020";
        String cycle3 = "2016-2018";

        System.out.println(architecte.creationDeFichierDeSortieArch(cycle1));
        System.out.println(architecte.creationDeFichierDeSortieArch(cycle2));
        System.out.println(architecte.creationDeFichierDeSortieArch(cycle3));
    }
}