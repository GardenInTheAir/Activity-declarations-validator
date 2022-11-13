/**
 * Cette classe fait la manipulation d'un fichier JSON en suivant les exigences du projet Sprint 2 et quelque exigences du sprint 1
 * du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
 */

import net.sf.json.JSONObject;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertThrows;

class AnalyseurJsonTest {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat( "yyyy-MM-dd" );
    Date DATE_AVANT;
    Date DATE_APRES;
    Date DATE_AVANT_ARCH_DEUX;
    Date DATE_APRES_ARCH_DEUX;
    Date DATE_AVANT_ARCH_PRE;
    Date DATE_APRES_ARCH_PRE;

    private final String CYCLE = "2019-2022";
    AnalyseurJson fichier;

    AnalyseurJsonTest() throws ParseException {
    }

    @BeforeEach
    void setUp() throws IOException, ParseException {
        DATE_AVANT = dateFormat.parse("2021-03-31");
        DATE_APRES = dateFormat.parse("2023-04-02");
        DATE_AVANT_ARCH_DEUX = dateFormat.parse("2018-03-31");
        DATE_APRES_ARCH_DEUX = dateFormat.parse("2020-04-02");
        DATE_AVANT_ARCH_PRE = dateFormat.parse("2016-03-31");
        DATE_APRES_ARCH_PRE = dateFormat.parse("2018-07-02");
        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
    }

    @AfterEach
    void tearDown(){
        fichier = null;
        DATE_AVANT = null;
        DATE_APRES = null;
        DATE_AVANT_ARCH_DEUX = null;
        DATE_APRES_ARCH_DEUX = null;
        DATE_AVANT_ARCH_PRE = null;
        DATE_APRES_ARCH_PRE = null;
    }

    @Test
    void recupererJson ()  {
        assertThrows(IOException.class, () -> {
            fichier.recupererJson();
        });
        assertThrows(ParseException.class, () -> {
            fichier.recupererJson();
        });
    }

    @Test
    void testerDateValide () throws ParseException {
        Assertions.assertTrue(fichier.validerDate("2022-06-01", DATE_AVANT, DATE_APRES ));
        Assertions.assertTrue(fichier.validerDate("2022-06-01", DATE_AVANT_ARCH_DEUX, DATE_APRES_ARCH_DEUX ));
        Assertions.assertTrue(fichier.validerDate("2022-06-01", DATE_AVANT_ARCH_PRE, DATE_APRES_ARCH_PRE));
    }
    @Test
    void testerVerifierDate () {
        Assertions.assertFalse(fichier.verifierDate ("2020-13-30"));
    }
    @Test
    void testerValiderCycle() {

        Assertions.assertFalse(fichier.validerCycle("2019-2022"));
    }
    @Test
    void validerHeuresTransfere() {
        int heur1 = -1;
        int heur2 = 7;
        int heur3 = 8;
        int heur4 = 0;

        Assertions.assertEquals(heur4,fichier.validerHeuresTransfere());
    }
    @Test
    void testerVerifierCategoriesExiste () {
        Assertions.assertFalse(fichier.verifierCategoriesExiste(AnalyseurJson.CATEGORIES, "music"));
    }
    @Test
    void testerStatusComplet() {
        int min = 41;
        int nbr = 42;
        String cycle = "2021-2023";
        Assertions.assertTrue(fichier.statusComplet(cycle,min, nbr));
    }
    @Test
    void verifierHeuresSupA10 (){
        Assertions.assertTrue(fichier.verifierHeuresSupA10 ());
    }
    @Test
    void calculerHeuresCycle() throws ParseException {
        Date DATE_AVANT = dateFormat.parse( "2019-05-31" );
        Date DATE_APRES = dateFormat.parse( "2022-06-02" );
        Assertions.assertEquals(38, fichier.calculerHeuresCycle(DATE_AVANT, DATE_APRES));
    }
    @Test
    void testerEstChiffres () {

        Assertions.assertTrue(fichier.estChiffres("01234"));
    }
    @Test
    void testerValiderHeureMax () {
        int nbrMax = 10;
        int nbr = 100;
        Assertions.assertEquals(10, fichier.validerHeureMax(nbr, nbrMax));
    }
    @Test
    void testerValiderHeureMinAtteinte () {
        int nbrMin = 999;
        int nbr = 1000;
        Assertions.assertTrue( fichier.validerHeureMinAtteinte(nbr, nbrMin));
    }
    @Test
    void testerValiderDescriptionActivites() {

        Assertions.assertTrue(fichier.validerDescriptionActivites());
    }
    @Test
    void testerEstEntierPositif () {
        Object objet = 1;
        Assertions.assertTrue( fichier.estEntierPositif(objet));
    }
    @Test
    void testerValiderNumDePermis ()  {

        Assertions.assertTrue(fichier.validerNumero_De_Permis ());
    }
    @Test
    void validerCycleExistent() {
        Assertions.assertTrue(fichier.validerCycleExistent ());
    }
    @Test
    void validerCycleOrdre() {
        Assertions.assertTrue(fichier.validerOrdre());
    }
    @Test
    void validerActiviteExistent() {
        Assertions.assertTrue(fichier.validerActiviteExistent());
    }
    @Test
    void validerNumDePermisExist() {
        Assertions.assertTrue(fichier.validerNumDePermisExist());
    }
    @Test
    void testerValiderChampHeuresTrans () {

        Assertions.assertTrue(fichier.validerChampHeuresTrans());
    }
    @Test
    void testerRecupererActiviteNonReconnues() {

        Assertions.assertFalse( fichier.recupererActiviteNonReconnues(AnalyseurJson.CATEGORIES).isEmpty());
        System.out.println(fichier.recupererActiviteNonReconnues(AnalyseurJson.CATEGORIES));
    }
    @Test
    void testerHeuresManquantes() {
        int heureCycleMin = 42;
        int heuresDeChaqueCycle = 40;
        String cycle = "2021-2023";
        Assertions.assertEquals( 2,fichier.heuresManquantes( cycle, heureCycleMin, heuresDeChaqueCycle ));
    }
    @Test
    void testerRecupererOrdre() {
        String str2 = "geologues";
        String str1 = "Psychologues";
        String str3 = "architectes";
        Assertions.assertTrue( fichier.recupererOrdre().equalsIgnoreCase(str3));
    }

    @Test
    void msgErreurMax10hParJour() {
        ArrayList <Object> msgErreurs = new ArrayList<>();

        assertThrows(ParseException.class, () -> {
            fichier.msgErreurMax10hParJour(msgErreurs, DATE_AVANT, DATE_APRES);
        });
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
    void msgErreurHeuresManquantes() {
        String cycle = "2021-2023";
        String msgErr1 = "Il manque " + fichier.heuresManquantes(cycle,55,56) +
                " heures de formation pour compléter le cycle.";
        String msgErr2 = "";
        String msgErr3 = null;
        Assertions.assertEquals(msgErr3,fichier.msgErreurHeuresManquantes ( cycle,55, 56 ));
        System.out.println(fichier.msgErreurHeuresManquantes ( cycle,55, 56 ));
    }
    @Test
    void msgErreurHeuresTransferees() {
        String cycle = "2021-2023";
        String msgErr1 = fichier.MSG_ERR_HEURE_TRANS_NEGATIF;
        String msgErr2 = fichier.MSG_ERR_HEURE_TRANS_SUP_MAX;
        String msgErr3 = null;
        String msgErr4 = "";
        Assertions.assertEquals(msgErr2,fichier.msgErreurHeuresTransferees());
        System.out.println(fichier.msgErreurHeuresTransferees());
    }
    @Test
    void msgErreurCategoPrincip() throws ParseException {
        Date datAvant = DATE_AVANT;
        Date datApres = DATE_APRES;
        String msgErr1 = "Le nombre d'heures déclarées dans les categories " + fichier.CATEGORIES_PRINCIPALES + " est de "
                + fichier.calculerHeuresPrincipales(datAvant,datApres) + ". Il faut avoir au moins 17 heures dans ces catégories.";
        String msgErr3 = null;
        String msgErr4 = "";
        Assertions.assertEquals(msgErr3,fichier.msgErreurCategoPrincip(datAvant,datApres));
        System.out.println(fichier.msgErreurCategoPrincip(datAvant,datApres));
    }

    @Test
    void extraireDate () throws ParseException {
        System.out.println(fichier.extraireDate (DATE_AVANT, DATE_APRES));
    }
    @Test
    void msgErreurActivitesNonReconnues() {
        System.out.println(fichier.msgErreurActivitesNonReconnues(fichier.CATEGORIES));

    }
    @Test
    void ensembleDeMsgErreurs() throws ParseException {
        String cycle = "2021-2023";
        Date datAvant = DATE_AVANT;
        Date datApres = DATE_APRES;
        assertThrows(ParseException.class, () -> {
            fichier.ensembleDeMsgErreurs(cycle, datAvant, datApres);
        });
    }
    @Test

    void msgErreurs() throws ParseException {
        String cycle ="2021-2023";
        Date datAvant = DATE_AVANT;
        Date datApres = DATE_APRES;

        System.out.println(fichier.msgErreurs(cycle, datAvant, datApres));

    }
    @Test
    void validerHeuresCycleArchi() throws ParseException {
        Date datAvant = DATE_AVANT;
        Date datApres = DATE_APRES;
        Assertions.assertTrue(fichier.validerHeuresCycleArchi(datAvant, datApres));

    }
    @Test
    void creerFichierSortieOrdreInvalide (){

        assertThrows(ParseException.class, () -> {
            fichier.creerFichierSortieOrdreInvalide ();
            System.out.println(fichier.creerFichierSortieOrdreInvalide ());
        });
    }
    @Test
    void sauvegarde(){
        assertThrows(IOException.class, () -> {
            fichier.sauvegarder(fichier.creerFichierSortieOrdreInvalide (),"src/main/resources/resultat.json");
            System.out.println(fichier.creerFichierSortieOrdreInvalide ());
        });
        assertThrows(NullPointerException.class, () -> {
            fichier.sauvegarder(fichier.creerFichierSortieOrdreInvalide (),"src/main/resources/resultat.json");
        });

    }


}