import net.sf.json.JSONObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class AnalyseurJsonTest {
    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @Test
    void testerDateValide () throws ParseException {
        Date DATE_AVANT = dateFormat.parse( "2019-05-31" );
        Date DATE_APRES = dateFormat.parse( "2022-06-02" );
        Assertions.assertTrue(AnalyseurJson.validerDate("2022-06-01", DATE_AVANT, DATE_APRES ));
    }
    @Test
    void testerVerifierDate ( ) throws ParseException {
        Assertions.assertFalse(AnalyseurJson.verifierDate ("2020-13-30"));
    }
    @Test
    void testervaliderCycle() throws ProjetException, ParseException, IOException {
        AnalyseurJson fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
        Assertions.assertFalse(fichier.validerCycle("2021-2022"));
    }
    @Test
    void testerVerifierCategoriesExiste () {
        Assertions.assertFalse(AnalyseurJson.verifierCategoriesExiste(AnalyseurJson.CATEGORIES, "voyage"));
    }
    @Test
    void testerStatusComplet() throws ProjetException, ParseException, IOException {
        AnalyseurJson fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
        Assertions.assertFalse(fichier.statusComplet(42, 41,"2021-2023"));
    }
    @Test
    void testervaliderHeureMax () {
        int nbrMax = 100;
        int nbr = 900;
        Assertions.assertEquals(100, AnalyseurJson.validerHeureMax(nbr, nbrMax));
    }
    @Test
    void testerValiderHeureMinAtteinte () {
        int nbrMax = 1000;
        int nbr = 900;
        Assertions.assertFalse( AnalyseurJson.validerHeureMinAtteinte(nbr, nbrMax));
    }
    @Test
    void testerEstEntierPositif () {
        Object objet = 1;
        Assertions.assertTrue( AnalyseurJson.estEntierPositif(objet));
    }
    @Test
    void testervaliderNumDePermis () throws IOException, ProjetException, ParseException {
        AnalyseurJson fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
        Assertions.assertTrue(AnalyseurJson.validerNumero_De_Permis ());
    }
    @Test
    void testerRecupererActiviteNonReconnues() throws IOException, ProjetException, ParseException {
        AnalyseurJson fichier = new AnalyseurJson("src/main/resources/declaration.json");
        fichier.recupererJson();
        Assertions.assertNotNull(fichier.recupererActiviteNonReconnues());
        System.out.println(fichier.recupererActiviteNonReconnues());
    }
    @Test
    void testerHeuresManquantes() {
        int heureCycleMin;
        int heuresDeChaqueCycle;
        String cycle;
        Assertions.assertEquals(0,AnalyseurJson.heuresManquantes());
    }
}