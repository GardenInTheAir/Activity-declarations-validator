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
    void setUp () throws ParseException, ProjetException, IOException {

        geo = new Geologues();
        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
    }
    @AfterEach
    void tearDown () {
        geo = null;
        fichier = null;

    }


    @Test
    void testerCalculerHeuresCours() throws ParseException {

        Assertions.assertEquals(23,geo.calculerHeuresCours());
    }

    @Test
    void testerCalculerHeuresProjetDeRech() throws ParseException {

        Assertions.assertEquals(0,geo.calculerHeuresProjetDeRech());
    }

    @Test
    void testerCalculerHeuresGroupeDeDiscussion() throws ParseException {

        Assertions.assertEquals(18,geo.calculerHeuresGroupeDeDiscussion());
    }

    @Test
    void testerCalculerHeuresPresentation() throws ParseException {

        Assertions.assertEquals(0,geo.calculerHeuresPresentation());

    }

    @Test
    void testerCalculerHeuresRedactionProf() throws ParseException {

        Assertions.assertEquals(30,geo.calculerHeuresRedactionProf());
    }

    @Test
    void testerCalculerHeuresListeMin17() throws ParseException {

        Assertions.assertEquals(17,geo.calculerHeuresListeMin17());

    }
    @Test
    void calculerTotalHeuresCycle() throws ParseException {
        Assertions.assertEquals(55,geo.calculerTotalHeuresCycle());
    }

    @Test
    void testerMsgErreurCategoCours() throws ParseException{
        String str1 = "Le nombre d'heures déclarées dans la categories cours est de " + geo.calculerHeuresCours() +
                ". Il faut avoir au moins 22 heures dans cette catégorie.";
        String str2 = null;
        String str3 = "";
        System.out.println(geo.msgErreurCategoCours ());
        Assertions.assertEquals(str3, geo.msgErreurCategoCours ());
    }

    @Test
    void testerMsgErreurCategoProjetDeRech() throws ParseException {
        String str1 = "Le nombre d'heures déclarées dans la categorie projet de recherche est de " + geo.calculerHeuresCours() +
                ". Il faut avoir au moins 3 heures dans cette catégorie.";
        String str2 = null;
        String str3 = "";
        System.out.println(geo.msgErreurCategoProjetDeRech());
        Assertions.assertEquals(str3, geo.msgErreurCategoProjetDeRech());
    }

    @Test
    void testerMsgErreurCategoGroupeDeDiscussion() throws ParseException {
        String str1 = "Le nombre d'heures déclarées dans la categories groupe de discussion est de " + geo.calculerHeuresGroupeDeDiscussion() +
                ". Il faut avoir au moins une heure dans cette categorie.";
        String str2 = null;
        String str3 = "";
        Assertions.assertEquals(str3, geo.msgErreurCategoGroupeDeDiscussion());
        System.out.println(geo.msgErreurCategoGroupeDeDiscussion());
    }
    @Test
    void testerMsgErreurMinHeuresCategories17h() throws ParseException {
        String str1 = "Le nombre d'heures déclarees dans les categories " + geo.CATEGORIES_17H_MIN + " ont un total de "
                + geo.calculerHeuresListeMin17() + " heures. Il faut avoir au moins 17 heures Dans toutes cettes categories.";
        String str2 = null;
        String str3 = "";
        System.out.println(geo.msgErreurMinHeuresCategories17h ());
        Assertions.assertEquals(str3, geo.msgErreurMinHeuresCategories17h ());

    }
    @Test
    void msgErreurMinHeuresCycle() throws ParseException, ProjetException {
        String str1 = "Le minimum de 55 heures par cycle n'est pas atteint. " + AnalyseurJson.heuresManquantes
                (55, geo.calculerTotalHeuresCycle()) + " heures vous restent pour que votre cycle soit complet et valide.";
        String str2 = null;
        String str3 = "";
        System.out.println(geo.msgErreurMinHeuresCycle());
        Assertions.assertEquals(str3, geo.msgErreurMinHeuresCycle());
    }
    @Test
    void verifierMinHeuresCours() throws ParseException {
        System.out.println(geo.verifierMinHeuresCours());
        Assertions.assertTrue(geo.verifierMinHeuresCours());
    }
    @Test
    void verifierMinHrsProjetDeRech() throws ParseException {
        System.out.println(geo.verifierMinHrsProjetDeRech());
        Assertions.assertTrue(geo.verifierMinHrsProjetDeRech());
    }
    @Test
    void verifierMinHeuresCategories17h() throws ParseException {
        System.out.println(geo.verifierMinHeuresCategories17h());
        Assertions.assertTrue(geo.verifierMinHeuresCategories17h());
    }
    @Test
    void verifierMinHeuresCycle() throws ParseException {
        System.out.println(geo.verifierMinHeuresCycle());
        Assertions.assertTrue(geo.verifierMinHeuresCycle());
    }
    @Test
    void statusCompletGeo() throws ParseException {
        System.out.println(geo.statusCompletGeo());
        Assertions.assertTrue(geo.statusCompletGeo());
    }

    @Test
    void msgErreurs() {
    }


    @Test
    void verifierHeuresSupA10() {
        Assertions.assertTrue(geo.verifierHeuresSupA10());
    }




    @Test
    void msgErreurMax10hParJour() throws ParseException {
        System.out.println(geo.msgErreurMax10hParJour());
    }


    @Test
    void msgErreurGlobal() throws ProjetException, ParseException {
        System.out.println(geo.msgErreurGlobal());
        System.out.println(geo.msgErreurGlobal().size());
    }

    @Test
    void creerFichierDeSortie() {
            assertThrows(ParseException.class, () -> {
                geo.creerFichierDeSortie();
            });
            assertThrows(IOException.class, () -> {
                geo.creerFichierDeSortie();
            });
        }

    @Test
    void sauvegarder() {
        assertThrows(ParseException.class, () -> {
            geo.sauvegarder(geo.creerFichierDeSortie(), "src/main/resources/resultat.json");
        });
        assertThrows(IOException.class, () -> {
            geo.sauvegarder(geo.creerFichierDeSortie(), "src/main/resources/resultat.json");
        });
    }
}