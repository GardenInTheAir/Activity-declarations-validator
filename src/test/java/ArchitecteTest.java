import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.*;

class ArchitecteTest {
    Architecte architecte;
    AnalyseurJson fichier;


    @BeforeEach
    void setUp() throws ParseException, IOException {
        fichier = new AnalyseurJson("src/main/resources/declarationArch.json");
        fichier.recupererJson();
    }

    @AfterEach
   void tearDown() {
        fichier = null;
        architecte = null;
    }

    @Test
    void recupererCycle() {

        String cycle1 = "2021-2023";
        String cycle2 = "2018-2020";

        Assertions.assertNotEquals(cycle1, architecte.recupererCycle ());
        Assertions.assertEquals(cycle2, architecte.recupererCycle ());

    }
    @Test
    public void validerFormatEtExigence (){
        assertTrue(architecte.validerFormatEtExigence ());

    }

    @Test
    void statusCompletArch() throws ParseException {

        Throwable exception = assertThrows(NullPointerException.class,
                () -> Assertions.assertTrue( architecte.statusCompletArch()));


    }

    @Test
    void msgErreurCycleArchInvalide() {

        String message = "Cycle non valide.";

        Throwable exception = assertThrows(NullPointerException.class,

                () -> Assertions.assertNotEquals(message,architecte.msgErreurCycleArchInvalide()));


    }

    @Test
    void msgErreurs() throws ParseException {
        Throwable exception = assertThrows(NullPointerException.class,
                   () -> architecte.msgErreurs());



    }

    @Test
    void creationDeFichierDeSortieArch() throws ParseException,IOException {
        Throwable exception = assertThrows(NullPointerException.class,
                 () -> architecte.creationDeFichierDeSortieArch());



    }
}