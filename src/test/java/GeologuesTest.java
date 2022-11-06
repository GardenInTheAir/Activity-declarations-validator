import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.text.ParseException;

class GeologuesTest {
    Geologues geo;
    AnalyseurJson fichier;


    GeologuesTest() throws ParseException {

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

        Assertions.assertEquals(12,geo.calculerHeuresCours());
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

        Assertions.assertEquals(37,geo.calculerHeuresListeMin17());

    }

    @Test
    void testerMsgErreurCategoCours() throws ParseException, ProjetException, IOException{
        String str1 = "Le nombre d'heures déclarées dans la categories cours est de " + geo.calculerHeuresCours() +
                ". Il faut avoir au moins 22 heures dans cette catégorie.";
        String str2 = null;
        String str3 = "";

        Assertions.assertNotEquals(str1, geo.msgErreurCategoCours());
    }

    @Test
    void testerMsgErreurCategoProjetDeRech() throws ParseException {
        String str1 = "Le nombre d'heures déclarées dans la categories cours est de " + geo.calculerHeuresProjetDeRech() +
                ". Il faut avoir au moins 3 heures dans cette catégorie.";
        String str2 = null;
        String str3 = "";
        Assertions.assertEquals(str3, geo.msgErreurCategoProjetDeRech());

    }

    @Test
    void testerMsgErreurCategoGroupeDeDiscussion() throws ParseException {
        String str1 = "Le nombre d'heures déclarées dans la categories cours est de " + geo.calculerHeuresGroupeDeDiscussion() +
                ". Il faut avoir au moins une heure dans cette catégorie.";
        String str2 = null;
        String str3 = "";
        Assertions.assertEquals(str1, geo.msgErreurCategoGroupeDeDiscussion());
    }

    @Test
    void msgErreurs() {
    }
}