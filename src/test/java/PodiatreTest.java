import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.*;

class PodiatreTest {
    Podiatre podiatre;
    AnalyseurJson fichier;


    @BeforeEach
    void setUp() throws IOException, ParseException {
        podiatre = new Podiatre();

        fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
    }

    @AfterEach
    void tearDown(){
        fichier = null;
        podiatre = null;
    }

    @Test
    void validernumPermis() {
        Assertions.assertTrue(podiatre.validernumPermis ());
    }


    @Test
    void verifierMinHeuresCyclePod() {
        Assertions.assertTrue(podiatre.verifierMinHeuresCyclePod());
    }

    @Test
    void statusCompletPod() throws ParseException {
        Assertions.assertTrue(podiatre.statusCompletPod());
    }

    @Test
    void validerExigencespPod() throws ParseException {
        Assertions.assertTrue(podiatre.validerExigencespPod());
    }

    @Test
    void msgErreurCategoCours() {
        assertThrows(ParseException.class, () -> {
            podiatre.msgErreurCategoCours();
        });
    }

    @Test
    void msgErreurCategoProjetDeRech() {
        assertThrows(ParseException.class, () -> {
            podiatre.msgErreurCategoProjetDeRech();
        });
    }

    @Test
    void msgErreurCategoGroupeDeDiscussion() {
        assertThrows(ParseException.class, () -> {
            podiatre.msgErreurCategoGroupeDeDiscussion();
        });
    }

    @Test
    void msgErreurMinHeuresCategories17h() {
        assertThrows(ParseException.class, () -> {
            podiatre.msgErreurMinHeuresCategories17h();
        });
    }

    @Test
    void msgErreurMinHeuresCyclePod() {
        assertThrows(ParseException.class, () -> {
            podiatre.msgErreurMinHeuresCyclePod();
        });
    }

    @Test
    void msgErreurVerifications() {
        assertThrows(ParseException.class, () -> {
            podiatre.msgErreurVerifications();
        });
    }

    @Test
    void msgErreurDateEtActivitesNonReconnues() {
        assertThrows(ParseException.class, () -> {
            podiatre.msgErreurDateEtActivitesNonReconnues();
        });
    }

    @Test
    void msgErreurGlobalPod() {
        assertThrows(ParseException.class, () -> {
            podiatre.msgErreurGlobalPod();
        });
    }

    @Test
    void creerFichierDeSortiePod() {
        assertThrows(ParseException.class, () -> {
            podiatre.creerFichierDeSortiePod();
        });
    }
}