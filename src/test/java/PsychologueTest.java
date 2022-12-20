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

class PsychologueTest {

    Psychologue psycho;
    AnalyseurJson fichier;

    @BeforeEach
    void setUp() throws ParseException, IOException {
        psycho = new Psychologue();
        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
    }

    @AfterEach
    void tearDown() {
        psycho = null;
        fichier = null;
    }

    @Test
    void calculerTotalHeuresCycle() {
        Assertions.assertEquals(10,psycho.calculerTotalHeuresCyclePsy());
    }


    @Test
    void verifierMinHeuresCours() throws ParseException {
        Assertions.assertFalse(psycho.verifierMinHeuresCours());
    }

    @Test
    void verifierMinHeuresCategories17h()  {
        Assertions.assertFalse(psycho.verifierMinHeuresCategories17h());
    }

    @Test
    void verifierMinHeuresCycle() {
        Assertions.assertFalse(psycho.verifierMinHeuresCycle());
    }

    @Test
    void statusCompletPsycho() throws ParseException {
        Assertions.assertFalse(psycho.statusCompletPsycho());
    }

    @Test
    void msgErreurMinHeuresCours() {
        assertThrows(ParseException.class, () -> {
            psycho.msgErreurMinHeuresCours();
        });
    }

    @Test
    void msgErreurMinHeuresCategories17h() {
        assertThrows(ParseException.class, () -> {
            psycho.msgErreurMinHeuresCategories17h();
        });
    }

    @Test
    void msgErreurMinHeuresCycle() {
        assertThrows(ParseException.class, () -> {
            psycho.msgErreurMinHeuresCycle();
        });
    }

    @Test
    void msgErreurVerifications() {
        assertThrows(ParseException.class, () -> {
            psycho.msgErreurVerifications();
        });
    }

    @Test
    void msgErreurGlobal() {
        assertThrows(ParseException.class, () -> {
            psycho.msgErreurGlobal();
        });
    }

    @Test
    void creerFichierDeSortie() {
        assertThrows(ParseException.class, () -> {
            psycho.creerFichierDeSortie();
        });
    }

    @Test
    void validernumPermis() {
        Assertions.assertTrue(psycho.validernumPermis());
    }

    @Test
    void validerExigencesPsy() throws ParseException {
        Assertions.assertTrue(psycho.validerExigencesPsy());
    }
}