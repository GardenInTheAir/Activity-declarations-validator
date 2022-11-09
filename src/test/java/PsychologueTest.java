import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.text.ParseException;

class PsychologueTest {

    psychologue psycho;
    AnalyseurJson fichier;

    @BeforeEach
    void setUp() throws ParseException, ProjetException, IOException {
        psycho = new psychologue();
        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
    }

    @AfterEach
    void tearDown() {
        psycho = null;
        fichier = null;
    }

    @Test
    void CalculerHeuresCours() throws ParseException {
        Assertions.assertEquals(10, psycho.calculerHeuresCours());
    }

    @Test
    void calculerHeuresConferences() throws ParseException {
        Assertions.assertEquals(0,psycho.calculerHeuresConferences());
    }

    @Test
    void calculerHeuresCategoriesMin17h() throws ParseException {
        Assertions.assertEquals(0,psycho.calculerHeuresCategoriesMin17h());
    }

    @Test
    void calculerTotalHeuresCycle() throws ParseException {
        Assertions.assertEquals(10,psycho.calculerTotalHeuresCycle());
    }

    @Test
    void verifierHeuresSupA10() {
        Assertions.assertFalse(psycho.verifierHeuresSupA10());
    }

    @Test
    void verifierMinHeuresCours() throws ParseException {
        Assertions.assertFalse(psycho.verifierMinHeuresCours());
    }

    @Test
    void verifierMinHeuresCategories17h() throws ParseException {
        Assertions.assertFalse(psycho.verifierMinHeuresCategories17h());
    }

    @Test
    void verifierMinHeuresCycle() throws ParseException {
        Assertions.assertFalse(psycho.verifierMinHeuresCycle());
    }

    @Test
    void statusCompletPsycho() throws ParseException {
        Assertions.assertFalse(psycho.statusCompletPsycho());
    }

    @Test
    void msgErreurMax10hParJour() {
    }

    @Test
    void msgErreurMinHeuresCours() {
    }

    @Test
    void msgErreurMinHeuresCategories17h() {
    }

    @Test
    void msgErreurMinHeuresCycle() {
    }

    @Test
    void msgErreurVerifications() {
    }

    @Test
    void msgErreurDateEtActivitesNonReconnues() {
    }

    @Test
    void msgErreurGlobal() {
    }

    @Test
    void creerFichierDeSortie() {
    }

    @Test
    void sauvegarder() {
    }
}