import org.junit.jupiter.api.*;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertThrows;

class AnalyseurJsonTest {
    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    AnalyseurJson fichier;

       @BeforeEach
       void setUp() throws ParseException, IOException {

           fichier = new AnalyseurJson("src/main/resources/declaration.json");
           fichier.recupererJson();

       }

       @AfterEach
       void tearDown(){
           fichier = null;
       }

    AnalyseurJsonTest() {
    }
    @Test
    void recupererJson () throws IOException {
            assertThrows(IOException.class, () -> {
                fichier.recupererJson();
            });

        fichier.recupererJson();
    }

    @Test
    void testerDateValide () throws ParseException {
        Date DATE_AVANT = dateFormat.parse( "2019-05-31" );
        Date DATE_APRES = dateFormat.parse( "2022-06-02" );
        Assertions.assertTrue(fichier.validerDate("2022-06-01", DATE_AVANT, DATE_APRES ));
    }
    @Test
    void testerVerifierDate () {
        Assertions.assertFalse(AnalyseurJson.verifierDate ("2020-13-30"));
    }
    @Test
    void testerValiderCycle() {

        Assertions.assertFalse(fichier.validerCycle("2019-2022"));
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
        int nbrMin = 999;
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
    void testerHeuresManquantes() {
        int heureCycleMin = 42;
        int heuresDeChaqueCycle = 40;

        Assertions.assertEquals(2,AnalyseurJson.heuresManquantes(heureCycleMin,heuresDeChaqueCycle));
    }
    @Test
    void testerRecupererOrdre() {
        String str2 = "geologues";
        String str1 = "Psychologues";
        String str3 = "architectes";
        Assertions.assertTrue( fichier.recupererOrdre().equalsIgnoreCase(str3));
    }
   @Test
    void testerValiderChampHeuresTrans () {

       Assertions.assertTrue(fichier.validerChampHeuresTrans());
   }
   @Test
    void testerValiderTouteHeuresActivites ()  {

       Assertions.assertTrue(fichier.validerTouteHeuresActivites());
   }
   @Test
    void validerFormatEtExigencePsychoGeo() {
       Assertions.assertTrue(fichier.validerFormatEtExigencePsychoGeo());
   }
   @Test

    void msgErreurDescriptionInvalide() {
       System.out.println(fichier.msgErreurDescriptionInvalide());
       System.out.println(fichier.msgErreurDescriptionInvalide().size());
   }
   @Test
    void msgErreurHeuresManquantes() {
       System.out.println(fichier.msgErreurHeuresManquantes ( 55, 56 ));
   }

   @Test
    void extraireDate () throws ParseException {
       System.out.println(fichier.extraireDate (fichier.DATE_AVANT, fichier.DATE_APRES));
   }
   @Test
    void msgErreurActivitesNonReconnues() {
       System.out.println(fichier.msgErreurActivitesNonReconnues(fichier.CATEGORIES));

   }
    @Test
    void msgErreurHeureInvalide() {
        System.out.println(fichier.msgErreurHeureInvalide());

    }
}