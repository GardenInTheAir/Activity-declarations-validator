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

class GeologuesTest {
    Geologues geo;
    AnalyseurJson fichier;


    GeologuesTest() {

    }

    @BeforeEach
    void setUp() throws IOException, ParseException {

        geo = new Geologues();
        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
    }
    @AfterEach
    void tearDown() {
        geo = null;
        fichier = null;

    }

    @Test
    void testerCalculerHeuresListeMin17() {

        Assertions.assertEquals(17,geo.calculerNbrHrsMin17());

    }
    @Test
    void calculerTotalHeuresCycle() {
        Assertions.assertEquals(55,geo.calculerTotalHeuresCycle());
    }

    @Test
    void testerMsgErreurCategoCours() {
        assertThrows(ParseException.class, () -> {
            geo.msgErreurCategoCours();
        });
    }

    @Test
    void testerMsgErreurCategoProjetDeRech() {
        assertThrows(ParseException.class, () -> {
            geo.msgErreurCategoProjetDeRech();
        });
    }

    @Test
    void testerMsgErreurCategoGroupeDeDiscussion()  {
        assertThrows(ParseException.class, () -> {

            geo.msgErreurCategoGroupeDeDiscussion();
        });
    }
    @Test
    void testerMsgErreurMinHeuresCategories17h()  {
        assertThrows(ParseException.class, () -> {

            geo.msgErreurMinHeuresCategories17h();
        });

    }
    @Test
    void msgErreurMinHeuresCycle() {
        assertThrows(ParseException.class, () -> {

            geo.msgErreurMinHeuresCycle();
        });
    }
    @Test
    void verifierMinHeuresCours() throws ParseException {
        Assertions.assertTrue(geo.verifierMinHeuresCours());
    }
    @Test
    void verifierMinHrsProjetDeRech() throws ParseException {
        Assertions.assertTrue(geo.verifierMinHrsProjetDeRech());
    }
    @Test
    void verifierMinHeuresCategories17h() throws ParseException {
        Assertions.assertTrue(geo.verifierMinHeuresCategories17h());
    }
    @Test
    void verifierMinHeuresCycle() throws ParseException {
        Assertions.assertTrue(geo.verifierMinHeuresCycle());
    }
    @Test
    void verifierMinHrsGroupeDeDiscussion() throws ParseException {
        Assertions.assertTrue(geo.verifierMinHrsGroupeDeDiscussion());
    }
    @Test
    void statusCompletGeo() throws ParseException {
        Assertions.assertTrue(geo.statusCompletGeo());
    }
    @Test
    void msgErreurVerifications() {
        assertThrows(ParseException.class, () -> {
            geo.msgErreurVerifications();
        });

    }

    @Test
    void msgErreurGlobal()  {
        assertThrows(ParseException.class, () -> {
            geo.msgErreurGlobal();
            System.out.println(geo.msgErreurGlobal());
        });
    }

    @Test
    void creerFichierDeSortie() {
            assertThrows(ParseException.class, () -> {
                geo.creerFichierDeSortie();
                System.out.println(geo.creerFichierDeSortie());
            });
            assertThrows(IOException.class, () -> {
                geo.creerFichierDeSortie();
            });
        }

    @Test
    void sauvegarder() {
        assertThrows(IOException.class, () -> {
            geo.sauvegarder(geo.creerFichierDeSortie(), "src/main/resources/resultat.json");
        });
    }

    @Test
    void validerNumPremis() {
        Assertions.assertTrue(geo.validerNumPremis());
    }

    @Test
    void validerExigencesGeo() throws ParseException {
        Assertions.assertTrue(geo.validerExigencesGeo());
    }
}