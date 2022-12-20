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
        Assertions.assertTrue(Podiatre.validernumPermis ());
    }
}