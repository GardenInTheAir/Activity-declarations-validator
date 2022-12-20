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
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ArchitecteTest {
    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    AnalyseurJson fichier;
    Architecte architecte;

    ArchitecteTest() throws ParseException {
    }

    @BeforeEach
    void setUp() throws IOException, ParseException {
        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
        architecte = new Architecte();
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
        String cycle4 = "2021-2023";
        String cycle5 = "2018-2020";

        Assertions.assertNotEquals(cycle4, architecte.recupererCycle ());
        Assertions.assertEquals(cycle5, architecte.recupererCycle ());
    }

    @Test
    void statusCompletArch() throws ParseException {

        Assertions.assertFalse(architecte.statusCompletArch());
        Assertions.assertFalse(architecte.statusCompletArch());
        Assertions.assertFalse(architecte.statusCompletArch());
    }
    @Test
    void statusCompletArch1() {

        assertThrows(NullPointerException.class,
                () -> Assertions.assertTrue( architecte.statusCompletArch()));

    }

    @Test
    void msgErreurCycleArchInvalide() {
        String message1 = "";
        String message3 = null;
        String message2 = "Cycle non valide.";

        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide());
        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide());
        Assertions.assertEquals(message1, architecte.msgErreurCycleArchInvalide());

    }
    @Test
    void msgErreurs1()  {
        assertThrows(NullPointerException.class,
                () -> architecte.msgErreurs());
    }

    @Test
    void msgErreurs() {
        assertThrows(ParseException.class, () -> {
            architecte.msgErreurs();
            System.out.println(architecte.msgErreurs());
        });

    }
//    @Test
//    public void validerFormatEtExigence (){
//        Assertions.assertTrue(architecte.validerFormatEtExigence ());
//
//    }

    @Test
    void creationDeFichierDeSortieArch() {

        assertThrows(ParseException.class, () -> {
            architecte.creationDeFichierDeSortieArch();
            System.out.println(architecte.creationDeFichierDeSortieArch());
        });
        assertThrows(IOException.class, () -> {
            architecte.creationDeFichierDeSortieArch();
        });
        assertThrows(NullPointerException.class,
                () -> architecte.creationDeFichierDeSortieArch());
    }

    @Test
    void validernumPermis() {
        Assertions.assertTrue(architecte.validernumPermis());
    }

    @Test
    void validerCycleArchi() {
        Assertions.assertTrue(architecte.validerCycleArchi());
    }

    @Test
    void validerDate() throws ParseException {
        Assertions.assertTrue(architecte.validerDate());
    }

    @Test
    void validerExigencesDeFormatArchi() throws ParseException {
        Assertions.assertTrue(architecte.validerExigencesDeFormatArchi());
    }

    @Test
    void calculeTotaleCycleArch() {
        Assertions.assertEquals(0,architecte.calculeTotaleCycleArch());
    }


//    @Test
//    void calculeTotaleCycle() {
//        Assertions.assertEquals(0,architecte.calculeTotaleCycle());
//    }
}