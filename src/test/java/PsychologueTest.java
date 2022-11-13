import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.assertThrows;


import static org.junit.jupiter.api.Assertions.*;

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
    void calculerHeuresCours() throws ParseException, IOException {
        Assertions.assertEquals(37, psycho.calculerHeuresCours());
        Assertions.assertNotEquals(22, psycho.calculerHeuresCours());
    }

    @Test
    void calculerHeuresConferences() throws ParseException {
        Assertions.assertEquals(10,psycho.calculerHeuresConferences());
        Assertions.assertNotEquals(0,psycho.calculerHeuresConferences());
    }

    @Test
    void calculerHeuresCategoriesMin17h() throws ParseException {
        Assertions.assertEquals(4,psycho.calculerHeuresCategoriesMin17h());
        Assertions.assertNotEquals(0,psycho.calculerHeuresCategoriesMin17h());
    }

    @Test
    void calculerTotalHeuresCycle() throws ParseException {
        Assertions.assertEquals(95,psycho.calculerTotalHeuresCycle());
        Assertions.assertNotEquals(10,psycho.calculerTotalHeuresCycle());
    }

    @Test
    void verifierMinHeuresCours() throws ParseException {
        Assertions.assertTrue(psycho.verifierMinHeuresCours());
    }

    @Test
    void verifierMinHeuresCategories17h() throws ParseException {
        Assertions.assertFalse(psycho.verifierMinHeuresCategories17h());
    }

    @Test
    void verifierMinHeuresCycle() throws ParseException {
        Assertions.assertTrue(psycho.verifierMinHeuresCycle());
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
    void msgErreurDateEtActivitesNonReconnues() {
        assertThrows(ParseException.class, () -> {
            psycho.msgErreurDateEtActivitesNonReconnues();
        });

    }

    @Test
    void msgErreurGlobal() {
        assertThrows(ParseException.class, () -> {
            psycho.creerFichierDeSortie();
        });

    }
}