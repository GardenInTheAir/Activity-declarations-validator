import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

class AnalyseurJsonTest {
    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    AnalyseurJson fichier;

       @BeforeEach
       void setUp () throws ProjetException, ParseException, IOException {

           fichier = new AnalyseurJson("src/main/resources/declaration.json");
           fichier.recupererJson();

       }

       @AfterEach
       void tearDown (){
           fichier = null;
       }

    AnalyseurJsonTest() {
    }

    @Test
    void testerDateValide () throws ParseException {
        Date DATE_AVANT = dateFormat.parse( "2019-05-31" );
        Date DATE_APRES = dateFormat.parse( "2022-06-02" );
        Assertions.assertTrue(AnalyseurJson.validerDate("2022-06-01", DATE_AVANT, DATE_APRES ));
    }
    @Test
    void testerVerifierDate ( ) {
        Assertions.assertFalse(AnalyseurJson.verifierDate ("2020-13-30"));
    }
    @Test
    void testerValiderCycle() {

        Assertions.assertFalse(fichier.validerCycle("2021-2022"));
    }
    @Test
    void testerVerifierCategoriesExiste () {
        Assertions.assertFalse(AnalyseurJson.verifierCategoriesExiste(AnalyseurJson.CATEGORIES, "voyage"));
    }
    @Test
    void testerStatusComplet() {
        int min = 41;
        int nbr = 42;
        Assertions.assertTrue(AnalyseurJson.statusComplet(min, nbr));
    }
    @Test
    void testerEstChiffres () {

        Assertions.assertTrue(AnalyseurJson.estChiffres("01234"));
    }
    @Test
    void testerValiderHeureMax () {
        int nbrMax = 10;
        int nbr = 100;
        Assertions.assertEquals(10, AnalyseurJson.validerHeureMax(nbr, nbrMax));
    }
    @Test
    void testerValiderHeureMinAtteinte () {
        int nbrMin = 1000;
        int nbr = 1000;
        Assertions.assertTrue( AnalyseurJson.validerHeureMinAtteinte(nbr, nbrMin));
    }
    @Test
    void testerValiderDescriptionActivites() {

        Assertions.assertTrue(fichier.validerDescriptionActivites());
    }
    @Test
    void testerEstEntierPositif () {
        Object objet = 1;
        Assertions.assertTrue( AnalyseurJson.estEntierPositif(objet));
    }
    @Test
    void testerValiderNumDePermis ()  {

        Assertions.assertTrue(AnalyseurJson.validerNumero_De_Permis ());
    }
    @Test
    void testerRecupererActiviteNonReconnues() {

        Assertions.assertFalse( fichier.recupererActiviteNonReconnues().isEmpty());
        System.out.println(fichier.recupererActiviteNonReconnues());
    }
    @Test
    void testerHeuresManquantes() throws ProjetException, ParseException {

        int heureCycleMin = 42;
        int heuresDeChaqueCycle = 40;

        Assertions.assertEquals(2,AnalyseurJson.heuresManquantes(heureCycleMin,heuresDeChaqueCycle));
    }
    @Test
    void testerRecupererOrdre() {

        String str = "Psychologues";

        Assertions.assertEquals(str, fichier.recupererOrdre());
    }
   @Test
    void testerValiderChampHeuresTrans () {

       Assertions.assertFalse(fichier.validerChampHeuresTrans());
   }
   @Test
    void testerValiderTouteHeuresActivites ()  {

       Assertions.assertTrue(fichier.validerTouteHeuresActivites());
   }
   @Test
    void testerStatusCompletPsycho () {

        Assertions.assertFalse(fichier.statusCompletPsycho());
   }
}